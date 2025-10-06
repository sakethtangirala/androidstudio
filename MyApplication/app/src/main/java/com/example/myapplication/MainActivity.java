package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.*;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    ArrayList<Integer> coeffs = new ArrayList<>(); ArrayList<Integer> expos = new ArrayList<>(); String[] operators;
    TextView text;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        text = findViewById(R.id.textView);
    }
    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.button_eq){
            if(hasErrors(text.getText()) || text.getText()=="ERROR"){
                text.setText("ERROR");
            } else {
                for(int j=0; j<2; j++) { //runs 2 times in case it doesn't simplify at first
                    operators = getOperators(text.getText());
                    int[] nums = getNums(text.getText(), "+-*");
                    coeffs.clear();
                    expos.clear();
                    for (int i = 0; i < nums.length; i++) {
                        if (i % 2 == 0) {
                            coeffs.add(nums[i]);
                        } else {
                            expos.add(nums[i]);
                        }
                    }
                    calculate();
                    formFinalAnswer(coeffs, expos);
                }
            }
        }
        else if(id == R.id.button_del){
            if (text.getText().length() > 0 && !text.getText().equals("ERROR")){
                text.setText(text.getText().subSequence(0, text.getText().length()-1));
            } else {
                text.setText("ERROR");
            }
        }
        else if(id == R.id.button_x){
            if(text.getText().length()==0 || text.getText().toString().charAt(text.getText().toString().length()-1)!='x'){
                text.setText(text.getText()+"x");
            }
        }
        else if(id == R.id.button_plus){text.setText(text.getText()+"+");}
        else if(id == R.id.button_minus){text.setText(text.getText()+"-");}
        else if(id == R.id.button_times){text.setText(text.getText()+"*");}
        else if(id == R.id.button0){text.setText(text.getText()+"0");}
        else if(id == R.id.button1){text.setText(text.getText()+"1");}
        else if(id == R.id.button2){text.setText(text.getText()+"2");}
        else if(id == R.id.button3){text.setText(text.getText()+"3");}
        else if(id == R.id.button4){text.setText(text.getText()+"4");}
        else if(id == R.id.button5){text.setText(text.getText()+"5");}
        else if(id == R.id.button6){text.setText(text.getText()+"6");}
        else if(id == R.id.button7){text.setText(text.getText()+"7");}
        else if(id == R.id.button8){text.setText(text.getText()+"8");}
        else if(id == R.id.button9){text.setText(text.getText()+"9");}
        else if(id == R.id.button_expo){text.setText(text.getText()+"^");}
        else if(id == R.id.button_clear){text.setText("");}
    }
    public int[] getNums(CharSequence txt, String s){
        StringTokenizer st = new StringTokenizer(txt.toString(), s);
        int coeff, expo;
        int[] ints = new int[st.countTokens()*2]; int i = 0;
        while(st.hasMoreTokens()) {
            String token = st.nextToken();
            if (token.contains("x")) {
                if (token.charAt(0) == 'x') {
                    coeff = 1;
                } else {
                    coeff = Integer.parseInt(token.substring(0, token.indexOf("x")));
                }
            } else {
                coeff = Integer.parseInt(token);
            }
            ints[i] = coeff;
            i++;
            if (token.contains("x")) {
                if (token.contains("^")) {
                    expo = Integer.parseInt(token.substring(token.indexOf("^")+1, token.length()));
                } else {
                    expo = 1;
                }
            } else {
                expo = 0;
            }
            ints[i] = expo;
            i++;
        }
        return ints;
    }
    public String add(ArrayList<Integer> coeffs, ArrayList<Integer> expos, int i){
        if(expos.get(i)==expos.get(i+1)){ //indexOutOfBounds exception on this line, fix error
            if(expos.get(i)==0){
                return ((coeffs.get(i)+coeffs.get(i+1))+"");
            } else if(expos.get(i)==1){
                return ((coeffs.get(i)+coeffs.get(i+1))+"x");
            } else {
                return ((coeffs.get(i)+coeffs.get(i+1))+"x^"+expos.get(i));
            }
        } else {
            return ("can't");
        }
    }
    public String sub(ArrayList<Integer> coeffs, ArrayList<Integer> expos, int i){
        coeffs.set(i+1, -1*coeffs.get(i+1));
        String ans = add(coeffs, expos, i);
        if(ans.equals("0") && coeffs.size()==2){
            return "0x"; //if answer is 0 removeDuds will take coeffs & expos out of lists and make them empty
        }
        return ans;
    }
    public String mul(ArrayList<Integer> coeffs, ArrayList<Integer> expos, int i){
        if(coeffs.get(i)==0 || coeffs.get(i+1)==0){
            return "0";
        } else {
            if(expos.get(i)==0 && expos.get(i+1)!=0){
                if(expos.get(i+1)==1){
                    return ((coeffs.get(i)*coeffs.get(i+1))+"x");
                } else {
                    return ((coeffs.get(i) * coeffs.get(i+1)) + "x^" + expos.get(i+1));
                }
            } else if(expos.get(i+1)==0 && expos.get(i)!=0){
                if(expos.get(i)==1){
                    return ((coeffs.get(i)*coeffs.get(i+1))+"x");
                } else {
                    return ((coeffs.get(i) * coeffs.get(i+1)) + "x^" + expos.get(i));
                }
            } else if(expos.get(i)==0 && expos.get(i+1)==0){
                return ((coeffs.get(i)*coeffs.get(i+1))+"");
            } else {
                return ((coeffs.get(i)*coeffs.get(i+1))+"x^"+(expos.get(i)+expos.get(i+1)));
            }
        }
    }
    public boolean hasErrors(CharSequence txt){
        if(invalidExtrema(txt) || incompleteStatement(txt) || doubleOperators(txt)){
            return true;
        }
        return false;
    }
    public boolean invalidExtrema(CharSequence txt){
        if(txt.toString().charAt(txt.toString().length()-1)=='+' || txt.toString().charAt(txt.toString().length()-1)=='-' || txt.toString().charAt(txt.toString().length()-1)=='*' || txt.toString().charAt(txt.toString().length()-1)=='^'){
            return true;
        }
        if(txt.toString().charAt(0)=='+' || txt.toString().charAt(0)=='-' || txt.toString().charAt(0)=='*' || txt.toString().charAt(0)=='^'){
            return true;
        }
        return false;
    }
    public boolean incompleteStatement(CharSequence txt){
        String[] str = txt.toString().split("");
        for(int i=0; i<str.length-1; i++){
            if(!str[i].equals("x")){
                if(str[i+1].equals("^")){
                    return true;
                }
            }
            if(str[i].equals("^")){
                if(str[i+1].equals("+") || str[i+1].equals("-") || str[i+1].equals("*") || str[i+1].equals("x")){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean doubleOperators(CharSequence txt){
        String[] str = txt.toString().split("");
        for(int i=0; i<str.length-1; i++){
            if(str[i].equals("+")){
                if(str[i+1].equals("-") || str[i+1].equals("*") || str[i+1].equals("+") || str[i+1].equals("^")){
                    return true;
                }
            }
            if(str[i].equals("-")){
                if(str[i+1].equals("-") || str[i+1].equals("*") || str[i+1].equals("+") || str[i+1].equals("^")){
                    return true;
                }
            }
            if(str[i].equals("*")){
                if(str[i+1].equals("-") || str[i+1].equals("*") || str[i+1].equals("+") || str[i+1].equals("^")){
                    return true;
                }
            }
            if(str[i].equals("^")){
                if(str[i+1].equals("-") || str[i+1].equals("*") || str[i+1].equals("+") || str[i+1].equals("^") || str[i+1].equals("x")){
                    return true;
                }
            }
        }
        return false;
    }
    public String[] getOperators(CharSequence txt) {
        String[] s = txt.toString().split("");
        String str = "";
        for (int i = 0; i < s.length; i++) {
            if (s[i].equals("+") || s[i].equals("-") || s[i].equals("*")) {
                str += s[i];
            }
        }
        return str.split("");
    }
    public void removeDuds(){
        for(int i=0; i<coeffs.size(); i++){
            if(coeffs.get(i)==0 && expos.get(i)==0){
                coeffs.remove(i);
                expos.remove(i);
                i--;
            }
        }
    }
    public void calculate(){
        for(int i=0; i<operators.length; i++){
            if(operators[i].equals("*")){
                String p = ("+"+mul(coeffs, expos, i));
                int[] temps = getNums(p, "+");
                coeffs.set(i, 0); expos.set(i, 0); expos.set(i+1, temps[1]); coeffs.set(i+1, temps[0]);
            }
        }
        removeDuds();
        ArrayList<String> ops = new ArrayList<>();
        for(int i=0; i<operators.length; i++){
            if(!operators[i].equals("*")){
                ops.add(operators[i]);
            }
        }
        for(int i=0; i<ops.size(); i++){
            if(ops.get(i).equals("+")){
                String p = (add(coeffs, expos, i)+"+");
                if(p.equals("can't+")){
                    continue;
                }
                int[] temps = getNums(p, "+"); coeffs.set(i, 0); expos.set(i, 0); expos.set(i + 1, temps[1]); coeffs.set(i + 1, temps[0]);
            } else if(ops.get(i).equals("-")){
                String p = (sub(coeffs, expos, i)+"+");
                if(p.equals("can't+")){
                    continue;
                }
                int[] temps = getNums(p, "+"); coeffs.set(i, 0); expos.set(i, 0); expos.set(i + 1, temps[1]); coeffs.set(i + 1, temps[0]);
            }
        }
        answerSort();
        removeDuds();
    }
    public void answerSort(){
        int[] coffs = new int[coeffs.size()];
        int[] exps = new int[expos.size()];
        int y=0;
        while(expos.size()>0){
            Integer max = expos.get(0);
            Integer corr = coeffs.get(0);
            for (int i = 1; i < expos.size(); i++) {
                if (expos.get(i) > max) {
                    max = expos.get(i);
                    corr = coeffs.get(i);
                }
            }
            exps[y] = max;
            coffs[y] = corr;
            expos.remove(max);
            coeffs.remove(corr);
            y++;
        }
        for(int i=0; i<exps.length; i++){
            expos.add(exps[i]);
            coeffs.add(coffs[i]);
        }
    }
    public void formFinalAnswer(ArrayList<Integer> coeffs, ArrayList<Integer> expos){
        String txt = "";
        for(int i=0; i<coeffs.size(); i++){
            if(expos.get(i)==0){
                if(i==0){
                    txt=(coeffs.get(i)+"+");
                } else {
                    txt += (coeffs.get(i) + "+");
                }
            } else if(expos.get(i)==1){
                if(i==0){
                    txt=(coeffs.get(i)+"x"+"+");
                } else {
                    txt+=(coeffs.get(i)+"x"+"+");
                }
            } else {
                if(i==0){
                    txt=(coeffs.get(i)+"x^"+expos.get(i)+"+");
                } else {
                    txt+=(coeffs.get(i)+"x^"+expos.get(i)+"+");
                }
            }
        }
        if(txt.indexOf("+-")>0) {
            for (int i = 0; i < txt.length()-1; i++) {
                if(txt.charAt(i)=='+'){
                    if(txt.charAt(i+1)=='-'){
                        txt=(txt.substring(0,i)+txt.substring(i+1));
                    }
                }
            }
        }
        text.setText(txt.substring(0, txt.length()-1));
        for(int i=0; i<coeffs.size(); i++){
            coeffs.remove(i);
            expos.remove(i);
        }
    }
}

package com.biki.demo;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;


public class test extends TagSupport
{
   //create variable with number(same name that we set i jsp page),
    //and create a setter method to get integer value.
    //we can use database and create a project by using this concepts
     private int number;

    public void setNumber(int number) {
        this.number = number;
    }
          
    @Override
    public int doStartTag() throws JspException 
    {
        
         //write any  business logic here or backend code provide here
        try 
        {
                 JspWriter out=pageContext.getOut();
        
                int a=100,sq;
                sq=number*number;
          
                out.write("square is "+sq);
                     
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }
   
        return SKIP_BODY;
    }    
}

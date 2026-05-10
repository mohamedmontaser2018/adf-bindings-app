package oracle.hr.adf.beans;

import java.sql.SQLException;

import javax.faces.event.ActionEvent;

import oracle.adf.model.BindingContext;
import oracle.adf.model.binding.DCIteratorBinding;
import oracle.adf.view.rich.component.rich.input.RichInputText;
import oracle.adf.view.rich.component.rich.output.RichOutputText;

import oracle.binding.AttributeBinding;
import oracle.binding.BindingContainer;

import oracle.binding.OperationBinding;

import oracle.jbo.ViewObject;
import oracle.jbo.domain.Number;

public class BindingsBean {
    private RichInputText bonus;
    private RichOutputText countEmps;
    private RichInputText searchDeptID;

    public BindingsBean() {
    }

    public void setBonus(RichInputText bonus) {
        this.bonus = bonus;
    }

    public RichInputText getBonus() {
        return bonus;
    }

    public void setCountEmps(RichOutputText countEmps) {
        this.countEmps = countEmps;
    }

    public RichOutputText getCountEmps() {
        return countEmps;
    }

    public void increaseSalary(ActionEvent actionEvent) {
          
        try {
            /// Retireve bonus value
             Number bonusVal = new Number(bonus.getValue());
            System.out.println("bonus Val : "+bonusVal);
            
             // Access Salary Attribute Binding
               BindingContainer bindingContainer =
                   BindingContext.getCurrent().getCurrentBindingsEntry();
                
           AttributeBinding salaryAttribute = 
                       (AttributeBinding) bindingContainer.get("Salary");
            
                 Number salary = (Number) salaryAttribute.getInputValue();
                  salaryAttribute.setInputValue(salary.add(Math.abs(bonusVal.intValue())));
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
           
    }

    public String countEmps() {
                  
        BindingContainer bindingContainer =
            BindingContext.getCurrent().getCurrentBindingsEntry();
            
              DCIteratorBinding empsDC =
                        (DCIteratorBinding) bindingContainer.get("Employees1Iterator");
                 int n = empsDC.getRowSetIterator().getRowCount();
                    System.out.println("n = "+n);
                     countEmps.setValue(n);
              /*
               ViewObject empsVO = empsDC.getViewObject();
                empsVO.setWhereClause("DEPARTMENT_ID = 30");
                empsVO.executeQuery(); 
              */
              
              
        return null;
    }

    public BindingContainer getBindings() {
        return BindingContext.getCurrent().getCurrentBindingsEntry();
    }

    public String resetTest() {
        BindingContainer bindings = getBindings();
        OperationBinding operationBinding = bindings.getOperationBinding("resetEmps");
        Object result = operationBinding.execute();
        if (!operationBinding.getErrors().isEmpty()) {
            return null;
        }
        return null;
    }

    public String filter() {
        BindingContainer bindings = getBindings();
        OperationBinding operationBinding = bindings.getOperationBinding("filterEmps");
        Object result = operationBinding.execute();
        if (!operationBinding.getErrors().isEmpty()) {
            return null;
        }
        return null;
    }

    public String filterEmployees() {
           BindingContainer bindingContainer =
                 BindingContext.getCurrent().getCurrentBindingsEntry();
            
              OperationBinding filterOper =
                  bindingContainer.getOperationBinding("filterEmps");
        
                filterOper.getParamsMap().put("deptId", getSearchDeptID().getValue());
                filterOper.execute();
        
        return null;
    }

    public void setSearchDeptID(RichInputText searchDeptID) {
        this.searchDeptID = searchDeptID;
    }

    public RichInputText getSearchDeptID() {
        return searchDeptID;
    }
}

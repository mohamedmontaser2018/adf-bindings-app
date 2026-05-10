package oracle.hr.adf.beans;

import java.util.ArrayList;

import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.faces.event.ValueChangeEvent;

import javax.faces.model.SelectItem;

import oracle.adf.model.BindingContext;
import oracle.adf.model.binding.DCIteratorBinding;
import oracle.adf.view.rich.component.rich.input.RichInputText;

import oracle.binding.BindingContainer;

import oracle.jbo.Row;
import oracle.jbo.RowSetIterator;
import oracle.jbo.ViewObject;
import oracle.jbo.uicli.binding.JUCtrlListBinding;

import org.apache.myfaces.trinidad.event.DisclosureEvent;
import oracle.jbo.domain.Number;
public class EventsBean {
    private RichInputText employeeAddress;
    private ArrayList<SelectItem> favouriteAllList;
    private List favouriteChoosenList;


    public void setFavouriteAllList(ArrayList<SelectItem> favouriteAllList) {
        this.favouriteAllList = favouriteAllList;
    }

    public ArrayList<SelectItem> getFavouriteAllList() {
        return favouriteAllList;
    }

    public void setFavouriteChoosenList(List favouriteChoosenList) {
        this.favouriteChoosenList = favouriteChoosenList;
    }

    public List getFavouriteChoosenList() {
        return favouriteChoosenList;
    }


    public EventsBean() {
         
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
          DCIteratorBinding dcIter = (DCIteratorBinding) bindingContainer.get("Favourites1Iterator");
          RowSetIterator favIter = dcIter.getViewObject().createRowSetIterator(null);
           

               favouriteAllList = new ArrayList<SelectItem>();
              
                        while(favIter.hasNext()){
                           Row favRow = favIter.next();
                         Number favId = (Number) favRow.getAttribute("FavouriteId");
                       String favName = (String) favRow.getAttribute("FavouriteName");
                       favouriteAllList.add(new SelectItem(favId, favName));
                   }
        
        
    }

    public void controlAddressValChg(ValueChangeEvent valueChangeEvent) {
        if (valueChangeEvent.getNewValue() == true){
             // is checked
             employeeAddress.setDisabled(true);
             employeeAddress.setValue(null);
        }else{
            // is not checked
            employeeAddress.setDisabled(false);
        }
          
    }

    public void setEmployeeAddress(RichInputText employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public RichInputText getEmployeeAddress() {
        return employeeAddress;
    }

    public void controlGenderValChg(ValueChangeEvent valueChangeEvent) {
        if( valueChangeEvent.getNewValue().equals("M")){
             System.out.println("Male");
             
        }else{
            System.out.println("Female");
            
        }
           
        
        
    }

    public void panelBoxListener(DisclosureEvent disclosureEvent) {
              System.out.println(  disclosureEvent.isExpanded()  );  
    }

    public void readCurrentDeptList(ActionEvent actionEvent) {

        /// Accessing Select one choice prog       

                BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
                JUCtrlListBinding list=(JUCtrlListBinding) bindingContainer.get("DepartmentId1");
                String selectedValue = list.getAttributeValue().toString();
                        
                        Row selectedRow = (Row)list.getSelectedValue();
                String deptName= selectedRow.getAttribute("DepartmentName").toString();
           
                System.out.println("department ID is " + selectedValue );
                System.out.println("department name is " + deptName);
            
                if(selectedRow.getAttribute("ManagerId").toString() != null){
                   String managerId= selectedRow.getAttribute("ManagerId").toString();
                    System.out.println("Mgr Id : "+managerId);
                }
             
             
               
    }

    public void changeDeptList(ValueChangeEvent valueChangeEvent) {
        
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
               
                       
               JUCtrlListBinding list=(JUCtrlListBinding) bindingContainer.get("DepartmentId1");
               String selectedValue = list.getAttributeValue().toString();
                       
                       Row selectedRow = (Row)list.getSelectedValue();
               String deptName= selectedRow.getAttribute("DepartmentName").toString();
               System.out.println("old department ID is " + selectedValue );
               System.out.println("old department name is " + deptName);
              
                  
                  // early update Model values
                  FacesContext contxt = FacesContext.getCurrentInstance();
               valueChangeEvent.getComponent().processUpdates(contxt);

               selectedRow = (Row)list.getSelectedValue();
               selectedValue = list.getAttributeValue().toString();
               deptName=  selectedRow.getAttribute("DepartmentName").toString();
               System.out.println("new department ID is " + selectedValue);
               System.out.println("new department name is " + deptName);
    }

    public void readSelectedTableData(ActionEvent actionEvent) {

        BindingContainer bindings = BindingContext.getCurrent().getCurrentBindingsEntry();
        DCIteratorBinding dcIter = (DCIteratorBinding) bindings.get("Employees1Iterator");
          ViewObject empsVO =  dcIter.getViewObject();
          RowSetIterator empsIter =   empsVO.createRowSetIterator(null);
        
                
                while(empsIter.hasNext()){
                   Row empsRow = empsIter.next();
                    if(empsRow.getAttribute("CheckFlag") == true){
                        System.out.println("emp id : "+empsRow.getAttribute("EmployeeId"));
                        System.out.println("last name : "+empsRow.getAttribute("LastName"));
                    }
                }
        
        
    }
}

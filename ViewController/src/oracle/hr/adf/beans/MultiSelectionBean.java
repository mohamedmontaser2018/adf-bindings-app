package oracle.hr.adf.beans;

import java.util.ArrayList;

import java.util.List;

import javax.faces.model.SelectItem;

import oracle.adf.model.BindingContext;

import oracle.adf.model.binding.DCIteratorBinding;
import oracle.adf.model.binding.DCIteratorBindingDef;

import oracle.binding.BindingContainer;
import oracle.jbo.domain.Number;
import oracle.jbo.Row;
import oracle.jbo.RowSetIterator;
import oracle.jbo.ViewObject;

public class MultiSelectionBean {
    public MultiSelectionBean(){
        System.out.println("Multi Constructor");
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
             DCIteratorBinding dcIter = (DCIteratorBinding) bindingContainer.get("Favourites1Iterator");
             RowSetIterator favIter = dcIter.getViewObject().createRowSetIterator(null);
               favouriteAllList = new ArrayList<SelectItem>();
                    System.out.println("count : "+favIter.getRowCount());
                           while(favIter.hasNext()){
                              Row favRow = favIter.next();
                            Number favId = (Number) favRow.getAttribute("FavouriteId");
                          String favName = (String) favRow.getAttribute("FavouriteName");
                          favouriteAllList.add(new SelectItem(favId, favName));
                      }
    }
    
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
        System.out.println("Now choosen Set Choosen List");
        
        
        if (favouriteChoosenList == null)
           favouriteChoosenList = new ArrayList();
        
        // read current iterator data
        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
        
        //   AttributeBinding employeeId = (AttributeBinding) bindingContainer.get("EmployeeId");
        DCIteratorBinding dcIter = (DCIteratorBinding) bindingContainer.get("EmpsFavourites3Iterator");
        ViewObject empsFavVO = dcIter.getViewObject();
        empsFavVO.executeQuery();
        RowSetIterator favIter = empsFavVO.createRowSetIterator(null);
        
               while(favIter.hasNext()){
                    Row favRow = favIter.next();
                    Number favId = (Number) favRow.getAttribute("FavId");
                   
        //                   for(Object item : favouriteChoosenList){
        //                       System.out.println("ittem : "+item);
        //                   }
                 if (!favouriteChoosenList.contains(favId)) {
                     System.out.println("this id found in iter not in list to be removed from iter: "+favId);
                     favIter.removeCurrentRow();
                   } else {
                     System.out.println("this id is duplicated in list and iter - remove from list so not to insert again : "+favId);
                     favouriteChoosenList.remove(favId);
                 }
        }
            // the remaining in the favouriteChoosenList to be inserted to iterator       
        System.out.println("finally list has :  no. records to be inserted : "+favouriteChoosenList.size());
        
         for (Object val : favouriteChoosenList) {
           
            Row row = empsFavVO.createRow();
             row.setAttribute("FavId", val);
             empsFavVO.insertRow(row);
             System.out.println("inserted : "+val);
         }        
                   
                   
        
        System.out.println("teest loop for the iter finally before commit");
        favIter = dcIter.getViewObject().createRowSetIterator(null);
        while(favIter.hasNext()){
         Row testRow = favIter.next();
          System.out.println("fav id : "+testRow.getAttribute("FavId"));
        }
        
              
              
        
    
    }

    public List getFavouriteChoosenList() {

        BindingContainer bindingContainer = BindingContext.getCurrent().getCurrentBindingsEntry();
        //  AttributeBinding employeeId = (AttributeBinding) bindingContainer.get("EmployeeId");
        
          DCIteratorBinding dcIter = (DCIteratorBinding) bindingContainer.get("EmpsFavourites3Iterator");
          RowSetIterator favIter = dcIter.getViewObject().createRowSetIterator(null);
        
            favouriteChoosenList = new ArrayList();
                   while(favIter.hasNext()){
                           Row favRow = favIter.next();
                         Number favId = (Number) favRow.getAttribute("FavId");
                      System.out.println("in while : fav id : "+favId);
                       favouriteChoosenList.add(favId);
                   }
        
        return favouriteChoosenList;
    }


}

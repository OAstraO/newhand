package tree;
import javax.swing.*;//导入swing这个包的所有类和接口

//定义tree3为MyComboBox

public class tree3 extends AbstractListModel<Integer> implements ComboBoxModel<Integer>{
    private final int[] layers = {5, 6, 7, 8, 9, 10, 11};
    int selectedItem;

    public tree3() {
        this.setSelectedItem(this.getElementAt(0));
    }

    @Override
    public Integer getElementAt(int index) {
        return layers[index];
    }

    @Override
    public int getSize() {
        return layers.length;
    }


    public Object getSelectedItem() {
        return selectedItem;
    }

    public void setSelectedItem(Object item) {
        selectedItem = (int) item;

    }
}
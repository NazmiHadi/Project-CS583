public class UserList{
    private User[] list;
    private int lastIndex = 0;
    
    public UserList() {
        this.list = new User[10];
    }
    
    public void add(User input){
        if(lastIndex > (this.list.length * 0.75)) {
            grow();
        }
        
        this.list[lastIndex] = input;
        this.lastIndex++;
    }
    
    private void grow(){
        User[] newList = new User[this.list.length * 2];
        
        for(int i = 0; i < lastIndex; i++) {
            newList[i] = list[i];
        }
        
        list = newList;
    }
    
    public void clear(){
        for(int i = 0; i < this.list.length; i++) {
            this.list[i] = null;
        }
        this.list = new User[10];
        this.lastIndex = 0;
    }
    
    public void print() {
        for (int i = 0; i < lastIndex; i++) {
            System.out.println(this.list[i]);
        }
    }
    
    public int length() {
        //not the actual length
        return this.lastIndex;
    }
    public User get(int i) {
        if (i > lastIndex) {
            System.out.println("Out of bounds");
            return null;
        }
        
        return this.list[i];
    }
}
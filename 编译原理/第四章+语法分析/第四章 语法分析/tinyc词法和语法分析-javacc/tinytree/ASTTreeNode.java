public class ASTTreeNode extends SimpleNode {

	private ASTTreeNode[] child = {null,null,null};
	private ASTTreeNode sibling;		
	private String stmtKind;	
	private String opKind;
	private String name;
	
	public ASTTreeNode(int i) {
    		super(i);
 	}

  	public ASTTreeNode(Tiny p, int i) {
   		super(p,i);
  	}
	
	public void setFirstChild(ASTTreeNode node){
		child[0]=node;
	}	
	public void setSecondChild(ASTTreeNode node){
		child[1]=node;
	}
	public void setThirdChild(ASTTreeNode node){
		child[2]=node;
	}
	public void setStmtKind(String s){
		stmtKind=s;
	}
	public void setOpKind(String s){
		opKind =s;
		
	}
	public void setName(String s){
		name = s;
	}
	public void setSibling(ASTTreeNode node){
		sibling = node;	
	}
	public String toString(){
		
		if (stmtKind!=null){
			if(name!=null){
				return stmtKind+"<"+name+">";	
			}else{
				return stmtKind;
			}			
		}else if(opKind!=null){
		 	if(name!=null){
				return opKind+"<"+name+">";	
			}else{
				return opKind;
		}} else {
			return name;
		}
		
	}
	public void dump(String prefix) {
    		System.out.println(toString(prefix));
    		prefix+="--";
    		boolean onlyOne = false;
    		for (int i = 0;i < child.length; ++i) {
				ASTTreeNode n = child[i];
				if (n != null) {
					
					n.dump(prefix+"child["+i+"]:");
				}
		if((!onlyOne)&&(sibling!=null)){
			sibling.dump(prefix+"sibling:");
			onlyOne=true;	
		}
    }
  }
}





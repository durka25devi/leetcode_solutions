class Solution {
    public String simplifyPath(String path) {
       ArrayList<String> list=new ArrayList();
        String[] str=path.split("/");

        for(String ss:str){
            if(ss.equals("") || ss.equals(".")) continue;
            else if(ss.equals("..")){
                if(!list.isEmpty())
                list.remove(list.size()-1);
            }
            else list.add(ss);

        }
        StringBuilder sb=new StringBuilder();
        for(String ss:list){
            sb.append("/").append(ss);
        }

        return sb.length()==0? "/":sb.toString();
        
    }
}
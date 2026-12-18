class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer>student=new ArrayDeque<>();
        Queue<Integer>sandwich=new ArrayDeque<>();

        for(int i=0;i<students.length;i++){
            student.offer(students[i]);
            sandwich.offer(sandwiches[i]);
        }
        int count=0;
        
        while(!student.isEmpty() && !sandwich.isEmpty()){
            int topstu=student.poll();
           
           
            if(topstu==sandwich.peek()){
                sandwich.poll();
                count=0;
            }
            else {
                student.offer(topstu);
                count++;
            }
            if(count==student.size()){
                break;
            }
        }

        return student.isEmpty() ? 0 : student.size();
        
    }
}
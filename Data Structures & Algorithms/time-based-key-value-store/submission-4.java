class MoodTime{
    List<Integer> time;
    Map<Integer, String> moods;
    public MoodTime(List<Integer> time, Map<Integer, String> moods){
        this.time = time;
        this.moods = moods;
    }
}
class TimeMap {
    Map<String, MoodTime> map;
    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(map.containsKey(key)){
            map.get(key).time.add(timestamp);
            map.get(key).moods.put(timestamp, value);
        }
        else{
            map.put(key, new MoodTime(new ArrayList<>(), new HashMap<>()));
            map.get(key).time.add(timestamp);
            map.get(key).moods.put(timestamp,value);
        }
        // System.out.println(map.get(key).moods);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        List<Integer> idx = map.get(key).time;

        int i = 0;
        int j = idx.size() - 1;

        while(i<=j){
            int m = (i+j)/2;
            // System.out.println(map.get(key).moods.get(idx.get(m)));
            if(idx.get(m) == timestamp) return map.get(key).moods.get(idx.get(m));
            if(idx.get(m)<timestamp){
                i = m + 1;
            }
            else{
                j = m - 1;
            }
        }
        return j == -1 ? "" : map.get(key).moods.get(idx.get(j));
    }
}

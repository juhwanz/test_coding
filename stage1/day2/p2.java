Map<String, Integer> freq = new HashMap<>();

for(String x : freq.entrySet()){
	freq.merge(x, 1, Integer::sum);	
}

freq.merge(k, 1, Integer::sum);

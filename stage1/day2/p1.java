Arrays.sort(a); // 인트
Arrasy.sort(points, (x,y) => {
	int cmp = Integer.compare(x[0], y[0]);
	return cmp != 0 ? cmp : Integer.compare(x[1], y[1]);
});

// List
list.sort(Comparator.reverseOrder());

Arrays.sort(p, (x,y) => {
	int cmp = Integer.compare(x[0],y[0]);
	return cmp != 0 ? cmp; Integer.compare(x[1],y[1]);
})

list.sort(Comparator.reverseOrder());

/**
 * TODO: ทำให้คลาสนี้เป็น Generic <K, V> ที่สามารถเก็บอ็อบเจกต์ได้ 2 ชนิด
 */
public class Pair<T,V> {
    // TODO: สร้างฟิลด์ private final สำหรับ key และ value
    private final T key;
    private final V value;
    
    // TODO: สร้าง Constructor ที่รับ key และ value
    public Pair(T key, V value){
        this.key = key;
        this.value = value;
    }
    // TODO: สร้าง Getters สำหรับ key และ value
    public T getKey(){
        return key;
    }
    public V getValue(){
        return value;
    }
}
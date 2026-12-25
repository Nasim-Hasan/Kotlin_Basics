fun main(){
    val name: String = "Alice";   // cannot be null
    val nickname: String? = null; // can be null
    val length = nickname?.length ?: 0;   // uses 0 if nickname (or .length) is null
    print("Length:$length");
}
public enum Telefone {
   IPhone(80), SAMSUNG (100), HUAWEI(20), ITEL(30); 
        
  
   private final int valor;
 
  public int getValor() {
    return valor;
}
private Telefone(int valor) {
    this.valor = valor;
}
 
  
}

package prac_12;
public class ArbolBinario {
    private Nodo root;
    
    public ArbolBinario() {
        root = null;
    }

    public void agregar(int valor){
        if (root == null) {
            root = new Nodo(valor);
        } else {
            agregarRecu(root, valor);
        }
    }
    private void agregarRecu(Nodo actual, int valor){
        if(valor > actual.getValor()){//a la derecha
            if(actual.getDerecha() == null){ //disponible
                actual.setDerecha(new Nodo(valor));
            }else{//ocupado
                agregarRecu(actual.getDerecha(), valor);
            }  
        }else if(valor < actual.getValor()){//valor es menor que alcual a la izquierda
           if(actual.getIzquierda()== null){ //disponible
                actual.setIzquierda(new Nodo(valor));
            }else{//ocupado
                agregarRecu(actual.getIzquierda(), valor);
            } 
        }
        }//else el valor esta repetido
        
        public void preOrder(){
            preOrderRecu(root);


        }
        private void preOrderRecu(Nodo actual) {
            if (actual != null) {
                System.out.println(actual.getValor());
                preOrderRecu(actual.getIzquierda());
                preOrderRecu(actual.getDerecha());
              
            }
        }
        public void postOrder(){
            postOrderRecu(root);

        }    
        private void postOrderRecu(Nodo actual){
            if(actual != null){
                postOrderRecu(actual.getIzquierda());
                postOrderRecu(actual.getDerecha());
                System.out.println(actual.getValor());
            }


        }

            

        }
    
    


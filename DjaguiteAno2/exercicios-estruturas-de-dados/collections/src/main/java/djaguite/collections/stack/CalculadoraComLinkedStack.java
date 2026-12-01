package djaguite.collections.stack;
import java.util.List;

public class CalculadoraComLinkedStack {
    
    public Double calcular(List<String> tokens) throws EmptyCollectionException {
        if (tokens == null) {
            throw new IllegalArgumentException("A lista de tokens não pode ser null");
        }

       LinkedStack<Double> linkedStack = new LinkedStack<>();

        for (String token : tokens) {

            if (token == null) {
                throw new IllegalArgumentException("A expressão contém um token null");
            }

            if (isOperador(token)) {
                if (linkedStack.size() < 2) {
                    throw new IllegalArgumentException("Operandos insufucientes.");
                }

                Double segundoOperando = linkedStack.pop();
                Double primeiroOperando = linkedStack.pop();
                
                Double resultadoDaOperacao = executarOperacao(primeiroOperando, segundoOperando, token);
                linkedStack.push(resultadoDaOperacao);
            } else {

                try{
                    Double numero = Double.valueOf(token);
                    linkedStack.push(numero);
                } catch(NumberFormatException ex){
                    throw new IllegalArgumentException("Token inválido" + token, ex);
                }
            }
        }
        if (linkedStack.size() != 1) {
            throw new IllegalArgumentException("A expressão postfix inválida. A operação deve devolver um único resultado no final.");
        }
        return linkedStack.pop();
    }

    private boolean isOperador(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private Double executarOperacao(Double token1, Double token2, String operador) {
        
        switch (operador) {
            case "+":
                return token1 + token2;
            case "-":
                return token1 - token2;
            
            case "*":
                return token1 * token2;
            
            case "/":
                if (token2 == 0) {
                    throw new IllegalArgumentException("Não é permitido a divisão por zero. Reavalie a expressão.");
                }     
                return token1 / token2;    
        
            default:
                throw new IllegalArgumentException("Operador inválido " + operador);
        }

    }
}

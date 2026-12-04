package V1;
public class ColaboradorComissionado extends Colaborador {
	private int valorVendas;
	private int percentualComissao;
	public int getValorVendas() {
		return this.valorVendas;
	}
	public void setValorVendas(int valorVendas) {
		if (valorVendas < 0) {
			this.valorVendas = 0;
		}
		this.valorVendas = valorVendas;
	}
	public int getPercentualComissao() {
		return this.valorVendas;
	}
	public void setPercentualComissao(int percentualComissao) {
		if (percentualComissao < 0) {
			this.percentualComissao = 0;
		}
		this.percentualComissao = percentualComissao;
	}
	public float calcularComissao() {
		return this.valorVendas * percentualComissao / 100;
	}
	@Override
	public float calcularSalarioFinal() {
		return this.getSalarioBase() + this.calcularComissao();
	}
}

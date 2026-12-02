SISTEMA DE BIBLIOTECA - JAVA 8 / ECLIPSE

COMO ABRIR NO ECLIPSE
1. Extraia o arquivo ZIP.
2. No Eclipse, escolha File > Import > General > Existing Projects into Workspace.
3. Selecione a pasta Biblioteca_Eclipse_Simples extraída e conclua a importação.
4. Para abrir a interface gráfica, abra src/app/TelaBiblioteca.java.
5. Clique com o botão direito no arquivo e escolha Run As > Java Application.

INTERFACE GRÁFICA
A tela foi feita com Swing (JFrame, JPanel, JLabel, JTextField, JButton, JComboBox,
JTextArea, JScrollPane, JTabbedPane e JOptionPane), conforme a apostila do Módulo 7.
Ela permite cadastrar livros, revistas, DVDs e usuários; realizar empréstimos e
devoluções; e consultar acervo, usuários e empréstimos ativos.

A classe TelaBiblioteca é somente a camada de apresentação. As regras de negócio
continuam na classe Biblioteca e nas classes do pacote modelo.

O programa original de console foi mantido em app/Main.java. Para executá-lo,
abra Main.java e escolha Run As > Java Application.

Compatibilidade: Java 8. Não é necessário instalar bibliotecas externas.

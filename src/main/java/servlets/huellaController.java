package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.conversor;

import java.io.IOException;

/**
 * Servlet implementation class huellaController
 */
@WebServlet("/huellaController")
public class huellaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public huellaController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		//request.getRequestDispatcher("/WEB-INF/vistas/huella.jsp").forward(request, response);
		String operacion=request.getParameter("op");
		String transporte;
		String error="";
		double kmDiarios=0;
		double diasSemana=0;
		double resultado=0;
		conversor conversor=new conversor();
		String compensacion="";
		String impacto="";
		
		
		if(operacion==null || operacion.isBlank())
			request.getRequestDispatcher("/WEB-INF/vistas/huella.jsp").forward(request, response);
		else {
			try {
				
				kmDiarios=Double.parseDouble(request.getParameter("km"));
				transporte=request.getParameter("transporte");
				diasSemana=Double.parseDouble(request.getParameter("dias"));
				switch(operacion) {
				case "CALC_SEMANAL":
						resultado=conversor.calcularSemanal(transporte,kmDiarios,diasSemana);
						
	
					break;
				case "CLASIFICAR_IMPACTO":
					resultado=conversor.calcularSemanal(transporte,kmDiarios,diasSemana);
					impacto=conversor.clasificarImpacto(resultado);
					
					
					break;
				case "PROPONER_COMPENSACION":
					resultado=conversor.calcularSemanal(transporte,kmDiarios,diasSemana);
					 compensacion=conversor.proponerCompensacion(resultado);
					
					 
				break;
				}
				
				request.setAttribute("op", operacion);
				request.setAttribute("kg", resultado);
				request.setAttribute("impacto", impacto);
				request.setAttribute("comp", compensacion);
				request.setAttribute("km", kmDiarios);
			}catch(NumberFormatException e){
				error="No ha introducido un valor válido";
				request.setAttribute("error", error);
			}finally {
				request.getRequestDispatcher("/WEB-INF/vistas/huella.jsp").forward(request, response);

			}

		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

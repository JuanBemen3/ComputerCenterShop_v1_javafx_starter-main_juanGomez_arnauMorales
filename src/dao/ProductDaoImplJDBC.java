package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.Statement;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.Types;

import model.Amount;
import model.Product;

public class ProductDaoImplJDBC implements ProductDao {
	private static final String DEFAULT_DB_URL = "jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE";
	private static final String DEFAULT_USER = "sa";
	private static final String DEFAULT_PASSWORD = "";

	private Connection conn;

	@Override
	public void connect() throws SQLException {
		String url = System.getProperty("computercenter.db.url", DEFAULT_DB_URL);
		String user = System.getProperty("computercenter.db.user", DEFAULT_USER);
		String password = System.getProperty("computercenter.db.password", DEFAULT_PASSWORD);
		
		try{conn = DriverManager.getConnection(DEFAULT_DB_URL, DEFAULT_USER, DEFAULT_PASSWORD);
		} catch (SQLException e) {
			throw new SQLException("No s'ha pogut connectar amb la base de dades.", e);
		    }

		// TODO RA2-ISSUE-02: obrir la connexio amb DriverManager i guardar-la a conn.
		// Pista: usa url, user i password, i comprova com es declara el connector al pom.xml.
		//throw pending("RA2-ISSUE-02 pendent: implementa la connexio JDBC amb DriverManager.");
	}

	@Override
	public void disconnect() throws SQLException {
		if (conn != null && !conn.isClosed()) {
			conn.close();
			System.out.println("Connexio tancada: " + conn.isClosed());
		}
	}

	@Override
	public void initSchema() throws SQLException {
		// TODO RA2-ISSUE-03: crear products, inventory_history i l'alias STOCK_ALERT_LIMIT.
		// Pista: resol-ho amb Statement i try-with-resources, i afegeix seed inicial si la taula es buida.
		String sqlProducts = """
				CREATE TABLE IF NOT EXISTS products (
		            id IDENTITY PRIMARY KEY,
		            name VARCHAR(80) NOT NULL UNIQUE,
		            wholesaler_price DECIMAL(10,2) NOT NULL,
		            available BOOLEAN NOT NULL,
		            stock INT NOT NULL
		        )
		        """;

		String sqlHistory = """
		        CREATE TABLE IF NOT EXISTS inventory_history (
		            id IDENTITY PRIMARY KEY,
		            product_id BIGINT NOT NULL,
		            action VARCHAR(40) NOT NULL,
		            quantity INT NOT NULL,
		            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
		            FOREIGN KEY (product_id) REFERENCES products(id)
		        )
		        """;

		/*String sqlInsert = """
		        INSERT INTO products(name, wholesaler_price, available, stock)
		        VALUES
		            ('SSD 1TB', 60.00, TRUE, 8),
		            ('RAM 32GB', 90.50, TRUE, 3),
		            ('Teclat mecanic', 45.00, TRUE, 6)
		        """;*/
		    
		String CREATE_STOCK_FUNCTION =
				"CREATE ALIAS IF NOT EXISTS STOCK_ALERT_LIMIT FOR \"dao.ProductDaoImplJDBC.stockAlertLimit\"";

		    try (Statement stmt = conn.createStatement()) {
		        stmt.execute(sqlProducts);
		        stmt.execute(sqlHistory);
		        //stmt.execute(sqlInsert);
		        stmt.execute(CREATE_STOCK_FUNCTION);
		    }
	            
		//throw pending("RA2-ISSUE-03 pendent: implementa DDL i inicialitzacio de l'esquema.");
	}

	@Override
	public ArrayList<Product> getInventory() throws SQLException {
		// TODO RA2-ISSUE-07: executar SELECT ordenat i convertir cada fila en Product amb mapProduct().
		ArrayList<Product> products = new ArrayList<>();
		
		String sql = """
				
				SELECT id, name, wholesaler_price, available, stock FROM products
				ORDER BY name ASC
				
				""";
		
		try(PreparedStatement ps = requireConnection().prepareStatement(sql)){
			
			try(ResultSet resultSet = ps.executeQuery()){		
				
				while(resultSet.next()) {
					
					products.add(mapProduct(resultSet));
					
				}
			}
		}
		
		return products;
		
		//throw pending("RA2-ISSUE-07 pendent: implementa consulta d'inventari i recorregut de ResultSet.");
	}

	@Override
	public Product findProductByName(String name) throws SQLException {
		// TODO RA2-ISSUE-07: buscar per nom amb PreparedStatement i retornar null si no hi ha resultat.
		
		String sql = """
				SELECT id, name, wholesaler_price, available, stock
				FROM products
				WHERE name = ?
				""";
		
		try(PreparedStatement ps = requireConnection().prepareStatement(sql)){
			ps.setString(1, name);
		
			try(ResultSet resultSet = ps.executeQuery()){
				
				if(resultSet.next()) {
					return mapProduct(resultSet);
				}
				
				return null;
			}
		
		}
		
		//throw pending("RA2-ISSUE-07 pendent: implementa consulta parametritzada per nom.");
	}

	@Override
	public int insertProduct(Product product) throws SQLException {
		// TODO RA2-ISSUE-04: inserir name, wholesaler_price, available i stock amb PreparedStatement.
		String sql = "INSERT INTO products (name, wholesaler_price, available, stock) VALUES (?, ?, ?, ?)";

	    try (PreparedStatement ps = requireConnection().prepareStatement(sql)) {
	        ps.setString(1, product.getName());
	        ps.setDouble(2, product.getWholesalerPrice().getValue());
	        ps.setBoolean(3, product.isAvailable());
	        ps.setInt(4, product.getStock());

	        return ps.executeUpdate();
	    }
		//throw pending("RA2-ISSUE-04 pendent: implementa insercio amb PreparedStatement.");
	}

	@Override
	public int updateStock(String name, int newStock) throws SQLException {
		// TODO RA2-ISSUE-05: actualitzar stock i available segons newStock amb PreparedStatement.
		String sql = "UPDATE products SET stock = ?, available = ? WHERE name = ?";

	    try (PreparedStatement ps = requireConnection().prepareStatement(sql)) {
	        ps.setInt(1, newStock);
	        ps.setBoolean(2, newStock > 0);
	        ps.setString(3, name);

	        return ps.executeUpdate();
	    }
		//throw pending("RA2-ISSUE-05 pendent: implementa actualitzacio d'estoc.");
	}

	@Override
	public int deleteProduct(String name) throws SQLException {
		// TODO RA2-ISSUE-06: eliminar per nom i comprovar files afectades.
		String sql = "DELETE FROM products WHERE name = ?";

	    try (PreparedStatement ps = requireConnection().prepareStatement(sql)) {
	        ps.setString(1, name);

	        return ps.executeUpdate();

	    } catch (SQLException e) {
	        if ("23503".equals(e.getSQLState())) {
	            throw new SQLException(
	                "No es pot eliminar el producte perquè té historial associat.", e);
	        }

	        throw e;
	    }
		//throw pending("RA2-ISSUE-06 pendent: implementa eliminacio controlada.");
	}

	@Override
	public void registerStockChange(String name, int unitsToAdd) throws SQLException {
		// TODO RA2-ISSUE-09: desactivar autoCommit, actualitzar estoc, inserir historial, commit o rollback.
		
		Connection conect = requireConnection();
		boolean commitPrevio = conect.getAutoCommit();
		
		try {
			conect.setAutoCommit(false);//los cambios quedaran pendientes hasta que se haga el commit
			
			String sql = "SELECT id, stock FROM products WHERE name = ?";
			long productId; //long porque es la tabla esta como BIGINT
			int currentStock;
			
			try(PreparedStatement ps = conect.prepareStatement(sql)){
				ps.setString(1, name);
				
				try(ResultSet resultSet = ps.executeQuery()){
					
					if(!resultSet.next()) {
						throw new SQLException("no existe el producto: " + name);
					}
					productId = resultSet.getLong("id");
					currentStock =  resultSet.getInt("stock");
				}
			}
			
			int newStock = currentStock + unitsToAdd;
			
			if (newStock < 0 ) {
				throw new SQLException("el stock no puede quedar por debajo de 0");
			}
			
			int updatedRows = updateStock(name, newStock);
			
			if (updatedRows != 1) {
				throw new SQLException("No se pudo actualizar el stock");
			}
			
			String sqlHistorial = """
					
					INSERT INTO inventory_history (product_id, action, quantity)
					VALUES(?,?,?)
					
					""";
			
			try(PreparedStatement ps = conect.prepareStatement(sqlHistorial)){
				ps.setLong(1, productId);
				ps.setString(2, unitsToAdd > 0 ? "ADD" : "REMOVE");
				ps.setInt(3, Math.abs(unitsToAdd)); // no permite convertir el resultado negativo en positivo para evitar que este el - ya que se entiende con el REMOVE
				ps.executeUpdate();
			}
			
			conect.commit();//confirmo los cambios realizados
		} catch(SQLException e) {
			conect.rollback();//si hay un error, se deshara cualquier cambio hecho
			throw e;
		}finally {
			conect.setAutoCommit(commitPrevio);//se restaura el autocommit que se hizo al inicio
		}
		
		//throw pending("RA2-ISSUE-09 pendent: implementa transaccio commit/rollback.");
	}

	@Override
	public boolean evaluateStockAlertWithProcedure(int stock) throws SQLException {
		// TODO RA2-ISSUE-10: cridar STOCK_ALERT_LIMIT amb CallableStatement i parametre d'entrada.
		String sql = "{ ? = call STOCK_ALERT_LIMIT(?) }";

	    try (CallableStatement call = requireConnection().prepareCall(sql)) {
	        call.registerOutParameter(1, Types.INTEGER);
	        call.setInt(2, stock);
	        call.execute();

	        return call.getInt(1) == 1;
	    }
		
		//throw pending("RA2-ISSUE-10 pendent: implementa procediment o alias amb CallableStatement.");
	}

	public static int stockAlertLimit(int stock) {
		return stock < 5 ? 1 : 0;
	}

	private Product mapProduct(ResultSet resultSet) throws SQLException {
		// TODO RA2-ISSUE-07: crear Product amb name, wholesaler_price, available, stock i assignar id.
		
		
		Product producto = new Product(
				resultSet.getString("name"),
				new Amount(resultSet.getDouble("wholesaler_price")),
				resultSet.getBoolean("available"),
				resultSet.getInt("stock")
				);
		
		
		producto.setId(resultSet.getInt("id"));
		
		return producto;
		//throw pending("RA2-ISSUE-07 pendent: implementa mapatge de ResultSet a Product.");
	}

	private SQLFeatureNotSupportedException pending(String message) {
		return new SQLFeatureNotSupportedException(message);
	}

	@SuppressWarnings("unused")
	private Connection requireConnection() throws SQLException {
		if (conn == null || conn.isClosed()) {
			throw new SQLException("Connexio no disponible. Revisa RA2-ISSUE-02.");
		}
		return conn;
	}
}


package za.ac.mycput.loanappgui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author azhar
 */
public class UserDB {

    private String custName;
    private String custSname;
    private String idNo;
    private boolean regCust;
    private String bankName;
    private String cardNo;
    private int loanAmount;
    private boolean loanQual;
    private String brCode;

    public UserDB() {
    }

    public UserDB(String custName, String custSname, String idNo, boolean regCust, String bankName, String cardNo, int loanAmount, boolean loanQual, String brCode) {
        this.custName = custName;
        this.custSname = custSname;
        this.idNo = idNo;
        this.regCust = regCust;
        this.bankName = bankName;
        this.cardNo = cardNo;
        this.loanAmount = loanAmount;
        this.loanQual = loanQual;
        this.brCode = brCode;
    }

    public String getCustName() {
        return custName;
    }

    public String getCustSname() {
        return custSname;
    }

    public String getIdNo() {
        return idNo;
    }

    public boolean isRegCust() {
        return regCust;
    }

    public String getBankName() {
        return bankName;
    }

    public String getCardNo() {
        return cardNo;
    }

    public int getLoanAmount() {
        return loanAmount;
    }

    public boolean isLoanQual() {
        return loanQual;
    }

    public String getBrCode() {
        return brCode;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public void setCustSname(String custSname) {
        this.custSname = custSname;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    public void setRegCust(boolean regCust) {
        this.regCust = regCust;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public void setLoanAmount(int loanAmount) {
        this.loanAmount = loanAmount;
    }

    public void setLoanQual(boolean loanQual) {
        this.loanQual = loanQual;
    }

    public void setBrCode(String brCode) {
        this.brCode = brCode;
    }

    @Override
    public String toString() {
        return "UserDB{" + "custName=" + custName + ", custSname=" + custSname + ", idNo=" + idNo + ", regCust=" + regCust + ", bankName=" + bankName + ", cardNo=" + cardNo + ", loanAmount=" + loanAmount + ", loanQual=" + loanQual + ", brCode=" + brCode + '}';
    }

    //Database Manager
    static final String DATABASE_URL = "jdbc:derby://localhost:1527/LoanApplicants";
    private final String username = "Administrator";
    private final String password = "password";

    public void save() {
        Connection connection = null;
        PreparedStatement statement = null;
        //PreparedStatement stat = null;
        int ok;
        String sql = "INSERT INTO CAREGIVERS VALUES (?,?,?,?,?,?,?,?,?)";

        try {
            connection = DriverManager.getConnection(DATABASE_URL, username, password);

            statement = connection.prepareStatement(sql);
            statement.setString(1, custName);
            statement.setString(2, custSname);
            statement.setString(3, idNo);
            statement.setBoolean(4, regCust);
            statement.setString(5, bankName);
            statement.setString(6, cardNo);
            statement.setInt(7, loanAmount);
            statement.setBoolean(8, loanQual);
            statement.setString(9, brCode);

            ok = statement.executeUpdate();
            if (ok > 0) {
                JOptionPane.showMessageDialog(null, "Success! The information have been saved");
            }

        } catch (SQLException sqlException) {
            JOptionPane.showMessageDialog(null, "Error " + sqlException.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error " + e.getMessage());
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(null, exception.getMessage(), "Warning", JOptionPane.ERROR_MESSAGE);

            }
            try {
                if (statement != null) {
                    connection.close();
                }
            } catch (Exception exception) {
                JOptionPane.showMessageDialog(null, exception.getMessage(), "Warning", JOptionPane.ERROR_MESSAGE);
            }

        }
    }
}

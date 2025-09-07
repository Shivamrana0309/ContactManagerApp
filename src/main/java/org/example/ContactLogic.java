package org.example;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ContactLogic extends Db{

    public ContactLogic() throws SQLException {
    }

    public void addContact(String name, String phone, String email) throws SQLException {
        String sql = "insert into contacts(name,phone_number,email_Address) values(?,?,?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1,name);
        st.setString(2,phone);
        st.setString(3,email);
        st.execute();
    }
    public void viewContact() throws SQLException {
        String sql = "Select * from contacts";
        PreparedStatement st = con.prepareStatement(sql);
        ResultSet rs = st.executeQuery();
        while(rs.next()){
            System.out.print(rs.getInt(1)+" : ");
            System.out.print(rs.getString(2)+" : ");
            System.out.print(rs.getString(3)+" : ");
            System.out.println(rs.getString(4));
        }
    }
    public void searchContact(int contact_ID) throws SQLException {
        String sql = "Select * from contacts where id = ? ";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1,contact_ID);
        ResultSet rs = st.executeQuery();
        while(rs.next()){
            System.out.print(rs.getInt(1)+" : ");
            System.out.print(rs.getString(2)+" : ");
            System.out.print(rs.getString(3)+" : ");
            System.out.println(rs.getString(4));
        }
    }
    public void updateContact(int contact_ID, ContactField field, String value) throws SQLException {
        String columnName = switch (field) {
            case NAME -> "name";
            case PHONE_NUMBER -> "phone_number";
            case EMAIL_ADDRESS -> "email_address";
            default -> throw new IllegalArgumentException("Invalid Argument Field " + field);
        };
        String sql = "update contacts set "+columnName+" = ? where id = ? ";
        PreparedStatement st = con.prepareStatement(sql);
        st.setString(1,value);
        st.setInt(2,contact_ID);
        st.execute();
    }
    public void deleteContact(int contact_ID) throws SQLException {
        String sql = "delete from contacts where id = ?";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1,contact_ID);
        st.execute();
    }
}

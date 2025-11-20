package db;

import android.content.Context;
import android.content.SyncRequest;
import android.database.sqlite.SQLiteDatabase;

public class DBHelper implements models.DBHelpers {
    public static final String DATABASE_NAME = "empresas.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_EMPRESAS = "empresas";
    public static final String COL_ID = "id";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_TELEFONO = "telefono";
    public static final String COL_DOMICILIO = "domicilio";
    public static final String COL_OBSERVACIONES="observaciones";

    public DBHelper(Context context) {
        super();
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crea la tabla de contactos con columnas básicas
        String createTableSql = "CREATE TABLE " + TABLE_EMPRESAS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOMBRE + " TEXT NOT NULL, " +
                COL_TELEFONO + " TEXT, " +
                COL_DOMICILIO + " TEXT" +
                COL_OBSERVACIONES+ "TEXT"+
                ")";
        db.execSQL(createTableSql);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Estrategia simple: descarta tabla y vuelve a crear (para cambios de versión)
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EMPRESAS);
        onCreate(db);
    }
}

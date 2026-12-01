;; 
;; To change this license header, choose License Headers in Project Properties. 
;; To change this template file, choose Tools | Templates 
;; and open the template in the editor.  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.sql

(ns AbDatabaseManagement (:require-macros [JR]))

(JR/register 'AbDatabaseManagement 'AbSqlBean '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :sqlCommandLog nil)
  (JR/fdefault this :GRANT_ALL nil)
  (JR/fdefault this :DOT_STAR nil)
  (JR/fdefault this :TO nil)
  (JR/fdefault this :AT_LOCALHOST nil)
  (JR/fdefault this :IDENTIFIED_BY nil)
  (JR/fdefault this :WITH_GRANT_OPTION nil)
  (JR/fdefault this :FAILED nil)
  (JR/fdefault this :GET_HOST_NAME nil)
  (JR/fdefault this :METHOD_ADD_USER nil)
  (JR/fdefault this :METHOD_ADD_USERS nil)
  (JR/fdefault this :METHOD_ADD_DB nil)
  (JR/fdefault this :METHOD_ADD_DATABASES nil)
  (JR/fdefault this :METHOD_ADD_TABLES nil)
  (JR/fdefault this :UNABLE_TO_CREATE_USER nil)
  (JR/fdefault this :UNABLE_TO_CREATE_DATABASE nil)
  (JR/fdefault this :UNABLE_TO_CREATE_TABLES nil)
  (JR/fdefault this :ADD_TABLES_RESULTS_LABEL nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :sqlCommandLog (StringMaker/jnew_0))
    (JR/fset this :GRANT_ALL "GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, INDEX, ALTER ON ")
    (JR/fset this :DOT_STAR ".*")
    (JR/fset this :TO " TO ")
    (JR/fset this :AT_LOCALHOST "@localhost")
    (JR/fset this :IDENTIFIED_BY " IDENTIFIED BY '")
    (JR/fset this :WITH_GRANT_OPTION "' WITH GRANT OPTION")
    (JR/fset this :FAILED "Failed")
    (JR/fset this :GET_HOST_NAME "getHostName()")
    (JR/fset this :METHOD_ADD_USER "addUser()")
    (JR/fset this :METHOD_ADD_USERS "addUsers()")
    (JR/fset this :METHOD_ADD_DB "addDb()")
    (JR/fset this :METHOD_ADD_DATABASES "addDatabases()")
    (JR/fset this :METHOD_ADD_TABLES "addTables()")
    (JR/fset this :UNABLE_TO_CREATE_USER "Unable to Create User: ")
    (JR/fset this :UNABLE_TO_CREATE_DATABASE "Unable to Create Database: ")
    (JR/fset this :UNABLE_TO_CREATE_TABLES "Unable to Create Tables")
    (JR/fset this :ADD_TABLES_RESULTS_LABEL "Add Table Results: ")
  this)

    
(defn jinit_1_oLorg_allbinary_business_init_db_DatabaseConnectionInfoInterface_ [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (AbSqlBean/jinit_1 this @l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(declare jinit_1_oLorg_allbinary_business_init_db_DatabaseConnectionInfoInterface_ jinit_1_oLorg_allbinary_business_init_db_DbConnectionInfo_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/allbinary/business/init/db/DatabaseConnectionInfoInterface;" jinit_1_oLorg_allbinary_business_init_db_DatabaseConnectionInfoInterface_]["Lorg/allbinary/business/init/db/DbConnectionInfo;" jinit_1_oLorg_allbinary_business_init_db_DbConnectionInfo_]] (rest jargs) jargs))

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbDatabaseManagement)] (jinit_1 o p_databaseConnectionInfoInterface) o))

    
(defn jinit_1_oLorg_allbinary_business_init_db_DbConnectionInfo_ [this p_connectionInfo]
  (let [ l_connectionInfo (volatile! p_connectionInfo)]
        (AbSqlBean/jinit_1 this @l_connectionInfo) (jinitfields this))
  this)

    
(defn jm_getHostName_0 [this]
  (let [ l_addr (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_addr (java.net.InetAddress/getLocalHost))
            (JR/jreturn (JR/invoke @l_addr :jm_getHostName_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget this :FAILED) this (JR/fget this :GET_HOST_NAME) @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_addDbUser_4 [this p_hostName p_db p_userName p_password]
  (let [ l_hostName (volatile! p_hostName) l_db (volatile! p_db) l_userName (volatile! p_userName) l_password (volatile! p_password) l_stringBuffer (volatile! nil) l_sqlStatement (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :GRANT_ALL))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_db)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :DOT_STAR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TO))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_userName)
        (JR/invoke @l_stringBuffer :jm_append_1 @l_hostName)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IDENTIFIED_BY))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_password)
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :WITH_GRANT_OPTION))
        (vreset! l_sqlStatement (JR/to-string-of @l_stringBuffer))
        (JR/invoke (JR/fget this :sqlCommandLog) :jm_append_1 @l_sqlStatement)
        (JR/invoke (JR/fget this :sqlCommandLog) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :NEW_LINE))
        (JR/invoke-super 'AbSqlBean this :jm_executeSQLStatement_1 @l_sqlStatement)
        true))
(JR/signature 'AbDatabaseManagement :jm_addDbUser_4 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_addDbUser_4)

    
(defn jm_addDbUser_3 [this p_db p_userName p_password]
  (let [ l_db (volatile! p_db) l_userName (volatile! p_userName) l_password (volatile! p_password) l_hostName (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDbUser_4 (JR/fget this :AT_LOCALHOST) @l_db @l_userName @l_password)
            (vreset! l_hostName (JR/invoke this :jm_getHostName_0))
            (if (some? @l_hostName)
                (do
                (JR/invoke this :jm_addDbUser_4 @l_hostName @l_db @l_userName @l_password)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_USER)) (JR/s @l_userName)) this (JR/fget this :METHOD_ADD_USER) @l_e)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'AbDatabaseManagement :jm_addDbUser_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_addDbUser_3)

    
(defn jm_addDb_1 [this p_db]
  (let [ l_db (volatile! p_db) l_sqlStatement (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_sqlStatement (str (JR/s (JR/fget (JR/fget this :sqlStrings) :CREATE_DATABASE)) (JR/s @l_db)))
            (JR/invoke (JR/fget this :sqlCommandLog) :jm_append_1 @l_sqlStatement)
            (JR/invoke (JR/fget this :sqlCommandLog) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :NEW_LINE))
            (JR/invoke-super 'AbSqlBean this :jm_executeSQLStatement_1 @l_sqlStatement)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s (JR/fget this :UNABLE_TO_CREATE_DATABASE)) (JR/s @l_db)) this (JR/fget this :METHOD_ADD_DB) @l_e)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'AbDatabaseManagement :jm_addDb_1 "Ljava/lang/String;" 'jm_addDb_1)




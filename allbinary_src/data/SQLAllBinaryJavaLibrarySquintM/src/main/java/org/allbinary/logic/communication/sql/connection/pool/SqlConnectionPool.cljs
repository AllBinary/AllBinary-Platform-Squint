;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.sql.connection.pool

(ns SqlConnectionPool (:require-macros [JR]))

(JR/register 'SqlConnectionPool nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SqlConnectionPool/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :stdUtil nil)
  (JR/fdefault this :connectionHashMap nil)
  (JR/fdefault this :FIRST_NEW_CONNECTION_CREATED nil)
  (JR/fdefault this :FIRST nil)
  (JR/fdefault this :NEW_CONNECTION_FOR nil)
  (JR/fdefault this :CREATED nil)
  (JR/fdefault this :NUMBER_OF_SQL_CONNECTIONS_FOR nil)
  (JR/fdefault this :NUMBER_OF_SQL_CONNECTION_VECTORS nil)
  (JR/fdefault this :IS nil)
  (JR/fdefault this :CONNECTION_ALLREADY_CLOSED nil)
  (JR/fdefault this :METHOD_GET nil)
  (JR/fdefault this :METHOD_ADD nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :stdUtil (JR/scall 'StdUtil :jm_getInstance_0))
    (JR/fset this :connectionHashMap nil)
    (JR/fset this :FIRST_NEW_CONNECTION_CREATED "First New Connection Created: ")
    (JR/fset this :FIRST "First ")
    (JR/fset this :NEW_CONNECTION_FOR "New Connection For ")
    (JR/fset this :CREATED " Created")
    (JR/fset this :NUMBER_OF_SQL_CONNECTIONS_FOR "Number Of Sql Connections for: ")
    (JR/fset this :NUMBER_OF_SQL_CONNECTION_VECTORS "Number Of Sql Connection Vectors: ")
    (JR/fset this :IS " is ")
    (JR/fset this :CONNECTION_ALLREADY_CLOSED "Connection AllReady Closed")
    (JR/fset this :METHOD_GET "get()")
    (JR/fset this :METHOD_ADD "add()")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SqlConnectionPool/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SqlConnectionPool)] (jinit_0 o) o))

    
(defn jm_get_1 [this p_url]
  (let [ l_url p_url l_connectionVector (volatile! nil) l_stringBuffer (volatile! nil) l_size (volatile! nil) l_sqlConnection (volatile! nil) l_i (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (nil? (JR/fget this :connectionHashMap))
                (do
                (JR/fset this :connectionHashMap (JR/invoke (JR/fget this :stdUtil) :jm_createHashMap_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :FIRST_NEW_CONNECTION_CREATED)) (JR/s l_url)) this (JR/fget this :METHOD_GET))))
                (JR/jreturn (java.sql.DriverManager/getConnection l_url)))
                (do
                (vreset! l_connectionVector (JR/invoke (JR/fget this :connectionHashMap) :jm_get_1 l_url))
                (if (nil? @l_connectionVector)
                    (do
                    (vreset! l_connectionVector (BasicArrayListD/jnew_0))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :FIRST))
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NEW_CONNECTION_FOR))
                        (JR/invoke @l_stringBuffer :jm_append_1 l_url)
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CREATED))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET))))
                    (JR/jreturn (java.sql.DriverManager/getConnection l_url)))
                    (if (== (JR/invoke @l_connectionVector :jm_size_0) 0)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :NEW_CONNECTION_FOR)) :jm_append_1 l_url) :jm_append_1 (JR/fget this :CREATED))) this (JR/fget this :METHOD_GET))))
                    (JR/jreturn (java.sql.DriverManager/getConnection l_url)))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (vreset! l_size (JR/invoke @l_connectionVector :jm_size_0))
                    (do (vreset! l_i 0)
                        (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
                        (vreset! l_sqlConnection (JR/invoke @l_connectionVector :jm_get_1 @l_i))
                        (if (not (JR/invoke @l_sqlConnection :jm_isClosed_0))
                            (do
                            (JR/invoke @l_connectionVector :jm_remove_1 @l_sqlConnection)
                            (JR/invoke (JR/fget this :connectionHashMap) :jm_put_2 l_url @l_connectionVector)
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                                (do
                                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NUMBER_OF_SQL_CONNECTIONS_FOR))
                                (JR/invoke @l_stringBuffer :jm_append_1 l_url)
                                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS))
                                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_connectionVector :jm_size_0))
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :NUMBER_OF_SQL_CONNECTION_VECTORS)) (JR/s (JR/invoke (JR/fget this :connectionHashMap) :jm_size_0))) this (JR/fget this :METHOD_GET))
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET))))
                            (JR/jreturn @l_sqlConnection))))))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NEW_CONNECTION_FOR))
                (JR/invoke @l_stringBuffer :jm_append_1 l_url)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CREATED))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_GET))))
            (JR/jreturn (java.sql.DriverManager/getConnection l_url))))))
(JR/signature 'SqlConnectionPool :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_add_2 [this p_url p_sqlConnection]
  (let [ l_url p_url l_sqlConnection p_sqlConnection l_connectionVector (volatile! nil) l_stringBuffer (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke l_sqlConnection :jm_isClosed_0))
                (do
                (vreset! l_connectionVector nil)
                (if (nil? (JR/fget this :connectionHashMap))
                    (do
                    (JR/fset this :connectionHashMap (JR/invoke (JR/fget this :stdUtil) :jm_createHashMap_0))
                    (vreset! l_connectionVector (BasicArrayListD/jnew_0))
                    (JR/invoke @l_connectionVector :jm_add_1 l_sqlConnection))
                    (do
                    (vreset! l_connectionVector (JR/invoke (JR/fget this :connectionHashMap) :jm_get_1 l_url))
                    (if (nil? @l_connectionVector)
                        (do
                        (vreset! l_connectionVector (BasicArrayListD/jnew_0))))
                    (JR/invoke @l_connectionVector :jm_add_1 l_sqlConnection)
                    (JR/invoke (JR/fget this :connectionHashMap) :jm_put_2 l_url @l_connectionVector)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NUMBER_OF_SQL_CONNECTIONS_FOR))
                    (JR/invoke @l_stringBuffer :jm_append_1 l_url)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IS))
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_connectionVector :jm_size_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :NUMBER_OF_SQL_CONNECTION_VECTORS)) (JR/s (JR/invoke (JR/fget this :connectionHashMap) :jm_size_0))) this (JR/fget this :METHOD_ADD))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget this :METHOD_ADD))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGPOOL))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :CONNECTION_ALLREADY_CLOSED) this (JR/fget this :METHOD_ADD)))))))
(JR/signature 'SqlConnectionPool :jm_add_2 "Ljava/lang/String;Ljava/sql/Connection;" 'jm_add_2)




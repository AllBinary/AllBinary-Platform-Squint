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
;; package org.allbinary.business.installer

(ns InitializerDatabase (:require-macros [JR]))

(JR/register 'InitializerDatabase nil '[])

(def jsv_MAXDB (atom 0))
(def jsv_MAX (atom 0))
(def jsv_MIN (atom 0))
(def jsv_MINPASSWORD (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAXDB [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXDB)
(defn jstatic_set_MAXDB [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXDB v))
(defn jstatic_MAX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX)
(defn jstatic_set_MAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX v))
(defn jstatic_MIN [] (JR/ensure-init jclinit-state jclinit) @jsv_MIN)
(defn jstatic_set_MIN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MIN v))
(defn jstatic_MINPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_MINPASSWORD)
(defn jstatic_set_MINPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MINPASSWORD v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAXDB 30)
    (reset! jsv_MAX 16)
    (reset! jsv_MIN 4)
    (reset! jsv_MINPASSWORD 0)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :adminDbUserName nil)
  (JR/fdefault this :adminDbPassword nil)
  (JR/fdefault this :adminJdbcDriver nil)
  (JR/fdefault this :adminSchema nil)
  (JR/fdefault this :adminServer nil)
  (JR/fdefault this :adminPort nil)
  (JR/fdefault this :initDb nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_Map_ [this p_abeClientInformation p_map]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_map (volatile! p_map) l_stringBuffer (volatile! nil) l_hashMap (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_values (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_keys (JR/invoke @l_map :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keys :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_key (JR/aget* @l_keyArray @l_index))
            (vreset! l_values (JR/invoke @l_map :jm_get_1 @l_key))
            (JR/invoke @l_hashMap :jm_put_2 (JR/new-string @l_key) (JR/new-string (JR/aget* @l_values 0)))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "key: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_key)
            (JR/invoke @l_stringBuffer :jm_append_1 " Value: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/aget* @l_values 0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getFormData()")))
        (JR/invoke this :jm_getFormData_2 @l_abeClientInformation @l_hashMap))
  this)

(declare jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_Map_ jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/Map;" jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_Map_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_2 [p_abeClientInformation p_map ]
  (let [o (JR/alloc 'InitializerDatabase)] (jinit_2 o p_abeClientInformation p_map) o))

    
(defn jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_util_HashMap_ [this p_abeClientInformation p_initHashMap]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_initHashMap (volatile! p_initHashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_2 @l_abeClientInformation @l_initHashMap))
  this)

    
(defn jm_getFormData_2 [this p_abeClientInformation p_hashMap]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_hashMap (volatile! p_hashMap) l_initializerData (volatile! nil) l_dbConnectionInfo (volatile! nil) l_adminDbName (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_initializerData (JR/scall 'InitializerData :jm_getInstance_0))
            (JR/invoke this :jm_setAdminDbUserName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :DBUSER)))
            (JR/invoke this :jm_setAdminDbPassword_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :DBPASSWORD)))
            (JR/invoke this :jm_setAdminJdbcDriver_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :ADMINJDBCDRIVER)))
            (JR/invoke this :jm_setAdminSchema_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :ADMINSCHEMA)))
            (JR/invoke this :jm_setAdminServer_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :ADMINSERVER)))
            (JR/invoke this :jm_setAdminPort_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :ADMINPORT)))
            (vreset! l_dbConnectionInfo (DbConnectionInfo/jnew_0))
            (vreset! l_adminDbName (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (JR/invoke @l_dbConnectionInfo :jm_setJdbcDriver_1 (JR/invoke this :jm_getAdminJdbcDriver_0))
            (JR/invoke @l_dbConnectionInfo :jm_setName_1 @l_adminDbName)
            (JR/invoke @l_dbConnectionInfo :jm_setUserName_1 (JR/invoke this :jm_getAdminDbUserName_0))
            (JR/invoke @l_dbConnectionInfo :jm_setPassword_1 (JR/invoke this :jm_getAdminDbPassword_0))
            (JR/invoke @l_dbConnectionInfo :jm_setSchema_1 (JR/invoke this :jm_getAdminSchema_0))
            (JR/invoke @l_dbConnectionInfo :jm_setServer_1 (JR/invoke this :jm_getAdminServer_0))
            (JR/invoke @l_dbConnectionInfo :jm_setPort_1 (JR/invoke this :jm_getAdminPort_0))
            (JR/fset this :initDb (DynamicInitDb/jnew_2 @l_abeClientInformation @l_dbConnectionInfo)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to get form data" this "getFormData()" @l_e)) :else (throw jt)))))))
(JR/signature 'InitializerDatabase :jm_getFormData_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/util/HashMap;" 'jm_getFormData_2)

    
(defn jm_isJdbcDriverValid_1 [this p_jdbcDriverClassPathString]
  (let [ l_jdbcDriverClassPathString (volatile! p_jdbcDriverClassPathString) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/for-name @l_jdbcDriverClassPathString) :jm_newInstance_0)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'InitializerDatabase :jm_isJdbcDriverValid_1 "Ljava/lang/String;" 'jm_isJdbcDriverValid_1)

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_isValid true)
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :adminJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :adminDbUserName) (InitializerDatabase/jstatic_MIN) (InitializerDatabase/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :adminDbPassword) (InitializerDatabase/jstatic_MINPASSWORD) (InitializerDatabase/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        @l_isValid))

    
(defn jm_getJdbcDriverValidationInfo_1 [this p_jdbcDriver]
  (let [ l_jdbcDriver (volatile! p_jdbcDriver) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "The JDBC driver (")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_jdbcDriver)
        (JR/invoke @l_stringBuffer :jm_append_1 ") you have provided is not valid.<br/>")
        (JR/to-string-of @l_stringBuffer)))
(JR/signature 'InitializerDatabase :jm_getJdbcDriverValidationInfo_1 "Ljava/lang/String;" 'jm_getJdbcDriverValidationInfo_1)

    
(defn jm_getInvalidInfo_0 [this]
  (let [ l_isValid (volatile! nil) l_isJdbcDriversValid (volatile! nil) l_stringBuffer (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_isValid true)
        (vreset! l_isJdbcDriversValid true)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :adminJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/invoke this :jm_getAdminJdbcDriver_0)))))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :adminDbUserName) (InitializerDatabase/jstatic_MIN) (InitializerDatabase/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Admin username should be < ") (JR/s (InitializerDatabase/jstatic_MAX)))) (JR/s " and > "))) (JR/s (InitializerDatabase/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :adminDbPassword) (InitializerDatabase/jstatic_MINPASSWORD) (InitializerDatabase/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Admin password should be < ") (JR/s (InitializerDatabase/jstatic_MAX)))) (JR/s " and > "))) (JR/s (InitializerDatabase/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not @l_isJdbcDriversValid)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'InitializerData :jm_getInstance_0) :jm_getJdbcDriverSolutionInfo_0))))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_createUsers_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :initDb) :jm_addUsers_0)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to Create Users" this "createUsers()" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_createDatabases_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :initDb) :jm_addDatabases_0)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to Create Databases" this "createDatabases()" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_createTables_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :initDb) :jm_addTables_0)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to Create Tables" this "createTables()" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_getAdminDbUserName_0 [this]
  (let []
        (JR/fget this :adminDbUserName)))

    
(defn jm_setAdminDbUserName_1 [this p_adminDbUserName]
  (let [ l_adminDbUserName (volatile! p_adminDbUserName)]
        (JR/fset this :adminDbUserName @l_adminDbUserName)))
(JR/signature 'InitializerDatabase :jm_setAdminDbUserName_1 "Ljava/lang/String;" 'jm_setAdminDbUserName_1)

    
(defn jm_getAdminDbPassword_0 [this]
  (let []
        (JR/fget this :adminDbPassword)))

    
(defn jm_setAdminDbPassword_1 [this p_adminDbPassword]
  (let [ l_adminDbPassword (volatile! p_adminDbPassword)]
        (JR/fset this :adminDbPassword @l_adminDbPassword)))
(JR/signature 'InitializerDatabase :jm_setAdminDbPassword_1 "Ljava/lang/String;" 'jm_setAdminDbPassword_1)

    
(defn jm_getAdminJdbcDriver_0 [this]
  (let []
        (JR/fget this :adminJdbcDriver)))

    
(defn jm_setAdminJdbcDriver_1 [this p_adminJdbcDriver]
  (let [ l_adminJdbcDriver (volatile! p_adminJdbcDriver)]
        (JR/fset this :adminJdbcDriver @l_adminJdbcDriver)))
(JR/signature 'InitializerDatabase :jm_setAdminJdbcDriver_1 "Ljava/lang/String;" 'jm_setAdminJdbcDriver_1)

    
(defn jm_getAdminSchema_0 [this]
  (let []
        (JR/fget this :adminSchema)))

    
(defn jm_setAdminSchema_1 [this p_adminSchema]
  (let [ l_adminSchema (volatile! p_adminSchema)]
        (JR/fset this :adminSchema @l_adminSchema)))
(JR/signature 'InitializerDatabase :jm_setAdminSchema_1 "Ljava/lang/String;" 'jm_setAdminSchema_1)

    
(defn jm_getAdminServer_0 [this]
  (let []
        (JR/fget this :adminServer)))

    
(defn jm_setAdminServer_1 [this p_adminServer]
  (let [ l_adminServer (volatile! p_adminServer)]
        (JR/fset this :adminServer @l_adminServer)))
(JR/signature 'InitializerDatabase :jm_setAdminServer_1 "Ljava/lang/String;" 'jm_setAdminServer_1)

    
(defn jm_getAdminPort_0 [this]
  (let []
        (JR/fget this :adminPort)))

    
(defn jm_setAdminPort_1 [this p_adminPort]
  (let [ l_adminPort (volatile! p_adminPort)]
        (JR/fset this :adminPort @l_adminPort)))
(JR/signature 'InitializerDatabase :jm_setAdminPort_1 "Ljava/lang/String;" 'jm_setAdminPort_1)




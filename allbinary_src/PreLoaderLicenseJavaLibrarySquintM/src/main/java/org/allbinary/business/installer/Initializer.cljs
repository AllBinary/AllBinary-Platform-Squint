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

(ns Initializer (:require-macros [JR]))

(JR/register 'Initializer nil '[])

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
  (JR/fdefault this :userJdbcDriver nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :userUserName nil)
  (JR/fdefault this :userPassword nil)
  (JR/fdefault this :userSchema nil)
  (JR/fdefault this :userServer nil)
  (JR/fdefault this :userPort nil)
  (JR/fdefault this :historyJdbcDriver nil)
  (JR/fdefault this :historyName nil)
  (JR/fdefault this :historyUserName nil)
  (JR/fdefault this :historyPassword nil)
  (JR/fdefault this :historySchema nil)
  (JR/fdefault this :historyServer nil)
  (JR/fdefault this :historyPort nil)
  (JR/fdefault this :logJdbcDriver nil)
  (JR/fdefault this :logName nil)
  (JR/fdefault this :logUserName nil)
  (JR/fdefault this :logPassword nil)
  (JR/fdefault this :logSchema nil)
  (JR/fdefault this :logServer nil)
  (JR/fdefault this :logPort nil)
  (JR/fdefault this :inventoryJdbcDriver nil)
  (JR/fdefault this :inventoryName nil)
  (JR/fdefault this :inventoryUserName nil)
  (JR/fdefault this :inventoryPassword nil)
  (JR/fdefault this :inventorySchema nil)
  (JR/fdefault this :inventoryServer nil)
  (JR/fdefault this :inventoryPort nil)
  (JR/fdefault this :staticPagesJdbcDriver nil)
  (JR/fdefault this :staticPagesName nil)
  (JR/fdefault this :staticPagesUserName nil)
  (JR/fdefault this :staticPagesPassword nil)
  (JR/fdefault this :staticPagesSchema nil)
  (JR/fdefault this :staticPagesServer nil)
  (JR/fdefault this :staticPagesPort nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_util_Map_ [this p_map]
  (let [ l_map (volatile! p_map) l_stringBuffer (volatile! nil) l_hashMap (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_key (volatile! nil) l_values (volatile! nil) l_index (volatile! nil)]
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
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

(declare jinit_1_oLjava_util_Map_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/util/Map;" jinit_1_oLjava_util_Map_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_map ]
  (let [o (JR/alloc 'Initializer)] (jinit_1 o p_map) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_initHashMap]
  (let [ l_initHashMap (volatile! p_initHashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 @l_initHashMap))
  this)

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_initializerData (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_initializerData (JR/scall 'InitializerData :jm_getInstance_0))
            (JR/fset this :userJdbcDriver (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERJDBCDRIVER)))
            (JR/fset this :userName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERNAME)))
            (JR/fset this :userUserName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERUSERNAME)))
            (JR/fset this :userPassword (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERPASSWORD)))
            (JR/fset this :userSchema (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERSCHEMA)))
            (JR/fset this :userServer (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERSERVER)))
            (JR/fset this :userPort (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :CUSTOMERPORT)))
            (JR/fset this :historyJdbcDriver (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYJDBCDRIVER)))
            (JR/fset this :historyName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYNAME)))
            (JR/fset this :historyUserName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYUSERNAME)))
            (JR/fset this :historyPassword (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYPASSWORD)))
            (JR/fset this :historySchema (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYSCHEMA)))
            (JR/fset this :historyServer (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYSERVER)))
            (JR/fset this :historyPort (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :HISTORYPORT)))
            (JR/fset this :logJdbcDriver (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGJDBCDRIVER)))
            (JR/fset this :logName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGNAME)))
            (JR/fset this :logUserName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGUSERNAME)))
            (JR/fset this :logPassword (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGPASSWORD)))
            (JR/fset this :logSchema (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGSCHEMA)))
            (JR/fset this :logServer (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGSERVER)))
            (JR/fset this :logPort (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :LOGPORT)))
            (JR/fset this :inventoryJdbcDriver (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYJDBCDRIVER)))
            (JR/fset this :inventoryName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYNAME)))
            (JR/fset this :inventoryUserName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYUSERNAME)))
            (JR/fset this :inventoryPassword (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYPASSWORD)))
            (JR/fset this :inventorySchema (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYSCHEMA)))
            (JR/fset this :inventoryServer (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYSERVER)))
            (JR/fset this :inventoryPort (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :INVENTORYPORT)))
            (JR/fset this :staticPagesJdbcDriver (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESJDBCDRIVER)))
            (JR/fset this :staticPagesName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESNAME)))
            (JR/fset this :staticPagesUserName (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESUSERNAME)))
            (JR/fset this :staticPagesPassword (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESPASSWORD)))
            (JR/fset this :staticPagesSchema (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESSCHEMA)))
            (JR/fset this :staticPagesServer (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESSERVER)))
            (JR/fset this :staticPagesPort (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_initializerData :STATICPAGESPORT))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to get form data" this "getFormData()" @l_e)) :else (throw jt)))))))
(JR/signature 'Initializer :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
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
(JR/signature 'Initializer :jm_isJdbcDriverValid_1 "Ljava/lang/String;" 'jm_isJdbcDriverValid_1)

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_isValid true)
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :userJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :userName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :userUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :userPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :historyJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :historyName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :historyUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :historyPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :logJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :logName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :logUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :logPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :inventoryJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :inventoryPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :staticPagesJdbcDriver)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :staticPagesName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :staticPagesUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (vreset! l_isValid false)))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :staticPagesPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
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
(JR/signature 'Initializer :jm_getJdbcDriverValidationInfo_1 "Ljava/lang/String;" 'jm_getJdbcDriverValidationInfo_1)

    
(defn jm_getJdbcDriverSolutionInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "The following describes the possible problems and solutions regarding the Jdbc Driver error(s):<p/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "1. A JDBC driver you specified is not in your classpath.<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "Solution 1: Move the JDBC driver into any directory specified in the existing classpath. <br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "Solution 2: Add the directory that contains the JDBC driver to the classpath.<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "Solution 3: Add the JDBC driver to the WEB-INF/lib directory where you installed this webapp.<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "2. The JDBC driver you specified does not exit.<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "Solution: Get a JDBC driver. <br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "3. The JDBC driver you specified is not valid.<br/>")
        (JR/invoke @l_stringBuffer :jm_append_1 "Solution: Use a valid JDBC driver.<p/>")
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getInvalidInfo_0 [this]
  (let [ l_isJdbcDriversValid (volatile! nil) l_stringBuffer (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_isJdbcDriversValid true)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :userJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/fget this :userJdbcDriver)))))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :userName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "User db name should be < ") (JR/s (Initializer/jstatic_MAXDB)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :userUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "User db username should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :userPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "User DB password should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :historyJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/fget this :historyJdbcDriver)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :historyName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "History db should be < ") (JR/s (Initializer/jstatic_MAXDB)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :historyUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "History db username should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :historyPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "History db password should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :logJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/fget this :logJdbcDriver)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :logName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Log db should be < ") (JR/s (Initializer/jstatic_MAXDB)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :logUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Log db username should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :logPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Log db password should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :inventoryJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/fget this :inventoryJdbcDriver)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Inventory db should be < ") (JR/s (Initializer/jstatic_MAXDB)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :inventoryUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Inventory db username should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :inventoryPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Inventory DB password should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke this :jm_isJdbcDriverValid_1 (JR/fget this :staticPagesJdbcDriver)))
            (do
            (vreset! l_isJdbcDriversValid false)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverValidationInfo_1 (JR/fget this :staticPagesJdbcDriver)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :staticPagesName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAXDB)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Static Pages db should be < ") (JR/s (Initializer/jstatic_MAXDB)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/fget this :staticPagesUserName) (Initializer/jstatic_MIN) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Static Pages db username should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MIN)))) (JR/s " characters in length.<br />")))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidNotRequired_3 (JR/fget this :staticPagesPassword) (Initializer/jstatic_MINPASSWORD) (Initializer/jstatic_MAX)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Static Pages DB password should be < ") (JR/s (Initializer/jstatic_MAX)))) (JR/s " and > "))) (JR/s (Initializer/jstatic_MINPASSWORD)))) (JR/s " characters in length.<br />")))))
        (if (not @l_isJdbcDriversValid)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getJdbcDriverSolutionInfo_0))))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_set_0 [this]
  (let [ l_userDbInitInfo (volatile! nil) l_historyDbInitInfo (volatile! nil) l_logDbInitInfo (volatile! nil) l_staticPagesDbInitInfo (volatile! nil) l_inventoryDbInitInfo (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Creating DB connection files" this "set()")
        (vreset! l_userDbInitInfo (UserDbInitInfo/jnew_1 false))
        (JR/invoke @l_userDbInitInfo :jm_setJdbcDriver_1 (JR/fget this :userJdbcDriver))
        (JR/invoke @l_userDbInitInfo :jm_setName_1 (JR/fget this :userName))
        (JR/invoke @l_userDbInitInfo :jm_setUserName_1 (JR/fget this :userUserName))
        (JR/invoke @l_userDbInitInfo :jm_setPassword_1 (JR/fget this :userPassword))
        (JR/invoke @l_userDbInitInfo :jm_setSchema_1 (JR/fget this :userSchema))
        (JR/invoke @l_userDbInitInfo :jm_setServer_1 (JR/fget this :userServer))
        (JR/invoke @l_userDbInitInfo :jm_setPort_1 (JR/fget this :userPort))
        (JR/invoke @l_userDbInitInfo :jm_setHasRead_1 true)
        (JR/invoke @l_userDbInitInfo :jm_write_0)
        (vreset! l_historyDbInitInfo (HistoryDbInitInfo/jnew_1 false))
        (JR/invoke @l_historyDbInitInfo :jm_setJdbcDriver_1 (JR/fget this :historyJdbcDriver))
        (JR/invoke @l_historyDbInitInfo :jm_setName_1 (JR/fget this :historyName))
        (JR/invoke @l_historyDbInitInfo :jm_setUserName_1 (JR/fget this :historyUserName))
        (JR/invoke @l_historyDbInitInfo :jm_setPassword_1 (JR/fget this :historyPassword))
        (JR/invoke @l_historyDbInitInfo :jm_setSchema_1 (JR/fget this :historySchema))
        (JR/invoke @l_historyDbInitInfo :jm_setServer_1 (JR/fget this :historyServer))
        (JR/invoke @l_historyDbInitInfo :jm_setPort_1 (JR/fget this :historyPort))
        (JR/invoke @l_historyDbInitInfo :jm_setHasRead_1 true)
        (JR/invoke @l_historyDbInitInfo :jm_write_0)
        (vreset! l_logDbInitInfo (LogDbInitInfo/jnew_1 false))
        (JR/invoke @l_logDbInitInfo :jm_setJdbcDriver_1 (JR/fget this :logJdbcDriver))
        (JR/invoke @l_logDbInitInfo :jm_setName_1 (JR/fget this :logName))
        (JR/invoke @l_logDbInitInfo :jm_setUserName_1 (JR/fget this :logUserName))
        (JR/invoke @l_logDbInitInfo :jm_setPassword_1 (JR/fget this :logPassword))
        (JR/invoke @l_logDbInitInfo :jm_setSchema_1 (JR/fget this :logSchema))
        (JR/invoke @l_logDbInitInfo :jm_setServer_1 (JR/fget this :logServer))
        (JR/invoke @l_logDbInitInfo :jm_setPort_1 (JR/fget this :logPort))
        (JR/invoke @l_logDbInitInfo :jm_setHasRead_1 true)
        (JR/invoke @l_logDbInitInfo :jm_write_0)
        (vreset! l_staticPagesDbInitInfo (StaticPagesDbInitInfo/jnew_1 false))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setJdbcDriver_1 (JR/fget this :staticPagesJdbcDriver))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setName_1 (JR/fget this :staticPagesName))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setUserName_1 (JR/fget this :staticPagesUserName))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setPassword_1 (JR/fget this :staticPagesPassword))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setSchema_1 (JR/fget this :staticPagesSchema))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setServer_1 (JR/fget this :staticPagesServer))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setPort_1 (JR/fget this :staticPagesPort))
        (JR/invoke @l_staticPagesDbInitInfo :jm_setHasRead_1 true)
        (JR/invoke @l_staticPagesDbInitInfo :jm_write_0)
        (vreset! l_inventoryDbInitInfo (InventoryDbInitInfo/jnew_1 false))
        (JR/invoke @l_inventoryDbInitInfo :jm_setJdbcDriver_1 (JR/fget this :inventoryJdbcDriver))
        (JR/invoke @l_inventoryDbInitInfo :jm_setName_1 (JR/fget this :inventoryName))
        (JR/invoke @l_inventoryDbInitInfo :jm_setUserName_1 (JR/fget this :inventoryUserName))
        (JR/invoke @l_inventoryDbInitInfo :jm_setPassword_1 (JR/fget this :inventoryPassword))
        (JR/invoke @l_inventoryDbInitInfo :jm_setSchema_1 (JR/fget this :inventorySchema))
        (JR/invoke @l_inventoryDbInitInfo :jm_setServer_1 (JR/fget this :inventoryServer))
        (JR/invoke @l_inventoryDbInitInfo :jm_setPort_1 (JR/fget this :inventoryPort))
        (JR/invoke @l_inventoryDbInitInfo :jm_setHasRead_1 true)
        (JR/invoke @l_inventoryDbInitInfo :jm_write_0)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Created DB connection files" this "set()")))




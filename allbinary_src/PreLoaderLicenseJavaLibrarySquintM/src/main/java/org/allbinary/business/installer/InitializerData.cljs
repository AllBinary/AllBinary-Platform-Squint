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

(ns InitializerData (:require-macros [JR]))

(JR/register 'InitializerData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InitializerData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :DBUSER nil)
  (JR/fdefault this :DBPASSWORD nil)
  (JR/fdefault this :ADMINJDBCDRIVER nil)
  (JR/fdefault this :ADMINSCHEMA nil)
  (JR/fdefault this :ADMINSERVER nil)
  (JR/fdefault this :ADMINPORT nil)
  (JR/fdefault this :CUSTOMERJDBCDRIVER nil)
  (JR/fdefault this :CUSTOMERNAME nil)
  (JR/fdefault this :CUSTOMERUSERNAME nil)
  (JR/fdefault this :CUSTOMERPASSWORD nil)
  (JR/fdefault this :CUSTOMERSCHEMA nil)
  (JR/fdefault this :CUSTOMERSERVER nil)
  (JR/fdefault this :CUSTOMERPORT nil)
  (JR/fdefault this :HISTORYJDBCDRIVER nil)
  (JR/fdefault this :HISTORYNAME nil)
  (JR/fdefault this :HISTORYUSERNAME nil)
  (JR/fdefault this :HISTORYPASSWORD nil)
  (JR/fdefault this :HISTORYSCHEMA nil)
  (JR/fdefault this :HISTORYSERVER nil)
  (JR/fdefault this :HISTORYPORT nil)
  (JR/fdefault this :LOGJDBCDRIVER nil)
  (JR/fdefault this :LOGNAME nil)
  (JR/fdefault this :LOGUSERNAME nil)
  (JR/fdefault this :LOGPASSWORD nil)
  (JR/fdefault this :LOGSCHEMA nil)
  (JR/fdefault this :LOGSERVER nil)
  (JR/fdefault this :LOGPORT nil)
  (JR/fdefault this :INVENTORYJDBCDRIVER nil)
  (JR/fdefault this :INVENTORYNAME nil)
  (JR/fdefault this :INVENTORYUSERNAME nil)
  (JR/fdefault this :INVENTORYPASSWORD nil)
  (JR/fdefault this :INVENTORYSCHEMA nil)
  (JR/fdefault this :INVENTORYSERVER nil)
  (JR/fdefault this :INVENTORYPORT nil)
  (JR/fdefault this :STATICPAGESJDBCDRIVER nil)
  (JR/fdefault this :STATICPAGESNAME nil)
  (JR/fdefault this :STATICPAGESUSERNAME nil)
  (JR/fdefault this :STATICPAGESPASSWORD nil)
  (JR/fdefault this :STATICPAGESSCHEMA nil)
  (JR/fdefault this :STATICPAGESSERVER nil)
  (JR/fdefault this :STATICPAGESPORT nil)
    (JR/fset this :DBUSER "DBUSER")
    (JR/fset this :DBPASSWORD "DBPASSWORD")
    (JR/fset this :ADMINJDBCDRIVER "ADMIN_JDBCDRIVER")
    (JR/fset this :ADMINSCHEMA "ADMINSCHEMA")
    (JR/fset this :ADMINSERVER "ADMINSERVER")
    (JR/fset this :ADMINPORT "ADMINPORT")
    (JR/fset this :CUSTOMERJDBCDRIVER "CUSTOMER_JDBCDRIVER")
    (JR/fset this :CUSTOMERNAME "CUSTOMERNAME")
    (JR/fset this :CUSTOMERUSERNAME "CUSTOMERUSERNAME")
    (JR/fset this :CUSTOMERPASSWORD "CUSTOMERPASSWORD")
    (JR/fset this :CUSTOMERSCHEMA "CUSTOMERSCHEMA")
    (JR/fset this :CUSTOMERSERVER "CUSTOMERSERVER")
    (JR/fset this :CUSTOMERPORT "CUSTOMERPORT")
    (JR/fset this :HISTORYJDBCDRIVER "HISTORY_JDBCDRIVER")
    (JR/fset this :HISTORYNAME "HISTORYNAME")
    (JR/fset this :HISTORYUSERNAME "HISTORYUSERNAME")
    (JR/fset this :HISTORYPASSWORD "HISTORYPASSWORD")
    (JR/fset this :HISTORYSCHEMA "HISTORYSCHEMA")
    (JR/fset this :HISTORYSERVER "HISTORYSERVER")
    (JR/fset this :HISTORYPORT "HISTORYPORT")
    (JR/fset this :LOGJDBCDRIVER "LOG_JDBCDRIVER")
    (JR/fset this :LOGNAME "LOGNAME")
    (JR/fset this :LOGUSERNAME "LOGUSERNAME")
    (JR/fset this :LOGPASSWORD "LOGPASSWORD")
    (JR/fset this :LOGSCHEMA "LOGSCHEMA")
    (JR/fset this :LOGSERVER "LOGSERVER")
    (JR/fset this :LOGPORT "LOGPORT")
    (JR/fset this :INVENTORYJDBCDRIVER "INVENTORY_JDBCDRIVER")
    (JR/fset this :INVENTORYNAME "INVENTORYNAME")
    (JR/fset this :INVENTORYUSERNAME "INVENTORYUSERNAME")
    (JR/fset this :INVENTORYPASSWORD "INVENTORYPASSWORD")
    (JR/fset this :INVENTORYSCHEMA "INVENTORYSCHEMA")
    (JR/fset this :INVENTORYSERVER "INVENTORYSERVER")
    (JR/fset this :INVENTORYPORT "INVENTORYPORT")
    (JR/fset this :STATICPAGESJDBCDRIVER "STATICPAGES_JDBCDRIVER")
    (JR/fset this :STATICPAGESNAME "STATICPAGESNAME")
    (JR/fset this :STATICPAGESUSERNAME "STATICPAGESUSERNAME")
    (JR/fset this :STATICPAGESPASSWORD "STATICPAGESPASSWORD")
    (JR/fset this :STATICPAGESSCHEMA "STATICPAGESSCHEMA")
    (JR/fset this :STATICPAGESSERVER "STATICPAGESSERVER")
    (JR/fset this :STATICPAGESPORT "STATICPAGESPORT")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InitializerData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InitializerData/jstatic_instance)))

    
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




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
;; package org.allbinary.logic.communication.sql

(ns AbSqlTableUtil (:require-macros [JR]))

(JR/register 'AbSqlTableUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbSqlTableUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :TABLE_LABEL nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :sqlStrings nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :TABLE_LABEL "Table: ")
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :sqlStrings (JR/scall 'SqlStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AbSqlTableUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbSqlTableUtil/jstatic_instance)))

    
(defn jm_backupTable_1 [this p_abSqlTable]
  (let [ l_abSqlTable p_abSqlTable l_tableName (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_tableName (JR/invoke l_abSqlTable :jm_getTableName_0))
            (JR/jreturn (str (JR/s (str (JR/s (JR/fget this :TABLE_LABEL)) (JR/s @l_tableName))) (JR/s " Backup Failed")))))))
(JR/signature 'AbSqlTableUtil :jm_backupTable_1 "Lorg/allbinary/logic/communication/sql/AbSqlTable;" 'jm_backupTable_1)

    
(defn jm_restoreTable_2 [this p_abSqlTable p_portion]
  (let [ l_abSqlTable p_abSqlTable l_portion p_portion l_tableName (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_tableName (JR/invoke l_abSqlTable :jm_getTableName_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TABLE_LABEL))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_tableName)
            (JR/invoke @l_stringBuffer :jm_append_1 " Restoration Failed")
            (JR/jreturn (JR/to-string-of @l_stringBuffer))))))
(JR/signature 'AbSqlTableUtil :jm_restoreTable_2 "Lorg/allbinary/logic/communication/sql/AbSqlTable;Lorg/allbinary/business/installer/Portion;" 'jm_restoreTable_2)




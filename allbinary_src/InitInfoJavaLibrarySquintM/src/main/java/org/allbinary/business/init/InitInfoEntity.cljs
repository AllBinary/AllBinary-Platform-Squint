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
;; package org.allbinary.business.init

(ns InitInfoEntity (:require-macros [JR]))

(JR/register 'InitInfoEntity 'InitSql '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :NOTHING nil)
  (JR/fdefault this :tableName nil)
  (JR/fdefault this :tableData nil)
  (JR/fdefault this :NOT_IN_DB nil)
  (JR/fdefault this :METHOD_GET nil)
  (JR/fdefault this :METHOD_IS nil)
  (JR/fdefault this :METHOD_ADD nil)
  (JR/fdefault this :CREATED_SUCCESS nil)
  (JR/fdefault this :FAILED_TO_CREATE nil)
    (JR/fset this :NAME "InitInfoEntity")
    (JR/fset this :NOTHING "NOTHING")
    (JR/fset this :tableName "initdata")
    (JR/fset this :NOT_IN_DB "Not In DB")
    (JR/fset this :METHOD_GET "get()")
    (JR/fset this :METHOD_IS "is()")
    (JR/fset this :METHOD_ADD "add()")
    (JR/fset this :CREATED_SUCCESS " Created Successfully")
    (JR/fset this :FAILED_TO_CREATE "Failed to create ")
  this)

    
(defn jinit_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (InitSql/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :CREATE_TABLE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableName))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :START))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NOTHING))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'InitInfo :jm_getInstance_0) :TESTING))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'InitInfo :jm_getInstance_0) :TESTHTMLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'InitInfo :jm_getInstance_0) :MAINPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlTypeStrings) :MAX_CHAR_COLUMN_NOT_NULL))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :PRIMARY_KEY))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :NOTHING))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :sqlStrings) :END))
        (JR/fset this :tableData (JR/to-string-of @l_stringBuffer))
        (JR/invoke this :jm_setTable_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InitInfoEntity)] (jinit_0 o) o))

    
(defn jm_get_0 [this]
  (let [ l_keyAndValue (volatile! nil) l_hashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_keyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/fget this :NOTHING) (JR/fget this :NOTHING))
            (vreset! l_hashMap (JR/invoke this :jm_getRow_1 @l_keyAndValue))
            (if (some? @l_hashMap)
                (do
                (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_set_1 @l_hashMap)
                (JR/jreturn true))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (JR/fget this :NOT_IN_DB) (JR/fget this :NAME) (JR/fget this :METHOD_GET))))
                (JR/jreturn false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :NAME) (JR/fget this :METHOD_GET) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_is_0 [this]
  (let [ l_keyAndValue (volatile! nil) l_hashMap (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_keyAndValue (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_keyAndValue :jm_put_2 (JR/fget this :NOTHING) (JR/fget this :NOTHING))
            (vreset! l_hashMap (JR/invoke this :jm_getRow_1 @l_keyAndValue))
            (if (some? @l_hashMap)
                (do
                (JR/jreturn true))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADER))
                    (do
                    (JR/scall 'PreLogUtil :jm_put_3 (JR/fget this :NOT_IN_DB) (JR/fget this :NAME) (JR/fget this :METHOD_IS))))
                (JR/jreturn false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :NAME) (JR/fget this :METHOD_IS) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let []
        (JR/invoke this :jm_updateWhere_3 (JR/fget this :NOTHING) (JR/fget this :NOTHING) (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_toHashMap_0))))

    
(defn jm_add_0 [this]
  (let [ l_values (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :NOTHING))
            (JR/invoke @l_values :jm_add_1 (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_getTesting_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_getTestHtmlPath_0))
            (JR/invoke @l_values :jm_add_1 (JR/invoke (JR/scall 'InitInfo :jm_getInstance_0) :jm_getMainPath_0))
            (JR/invoke this :jm_insert_1 @l_values))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRELOADERERROR))
                (do
                (JR/scall 'PreLogUtil :jm_putOE_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JR/fget this :NAME) (JR/fget this :METHOD_ADD) @l_e)))) :else (throw jt)))))))

    
(defn jm_createTable_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (if (JR/invoke-super 'InitSql this :jm_createTable_1 (JR/fget this :tableData))
            (do
            (str (JR/s (JR/fget this :tableName)) (JR/s (JR/fget this :CREATED_SUCCESS))))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :FAILED_TO_CREATE))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :tableData))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
            (JR/to-string-of @l_stringBuffer)))))




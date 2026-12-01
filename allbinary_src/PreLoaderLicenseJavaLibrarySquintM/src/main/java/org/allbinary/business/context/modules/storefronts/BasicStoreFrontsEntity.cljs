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
;; package org.allbinary.business.context.modules.storefronts

(ns BasicStoreFrontsEntity (:require-macros [JR]))

(JR/register 'BasicStoreFrontsEntity 'InitSql '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tableName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tableName "storefronts")
  this)

    
(defn jinit_0 [this]
  (let []
        (InitSql/jinit_1 this (UserDbInitInfo/jnew_0)) (jinitfields this)
        (JR/invoke this :jm_setTable_1 (JR/fget this :tableName)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicStoreFrontsEntity)] (jinit_0 o) o))

    
(defn jm_getStoreFrontInterface_1 [this p_name]
  (let [ l_name (volatile! p_name) l_keysAndValues (volatile! nil) l_storeHashMap (volatile! nil)]
        (vreset! l_keysAndValues (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_keysAndValues :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_name)
        (vreset! l_storeHashMap (JR/invoke-super 'InitSql this :jm_getRow_1 @l_keysAndValues))
        (if (nil? @l_storeHashMap)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such Store: ") (JR/s @l_name))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :FACTORYERROR))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "StoreFront: ") (JR/s (JR/to-string-of @l_storeHashMap))) this "getStore()")))
        (BasicStoreFront/jnew_1 @l_storeHashMap)))
(JR/signature 'BasicStoreFrontsEntity :jm_getStoreFrontInterface_1 "Ljava/lang/String;" 'jm_getStoreFrontInterface_1)




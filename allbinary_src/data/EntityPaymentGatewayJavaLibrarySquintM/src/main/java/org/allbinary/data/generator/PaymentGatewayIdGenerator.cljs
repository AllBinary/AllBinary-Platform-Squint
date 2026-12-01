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
;; package org.allbinary.data.generator

(ns PaymentGatewayIdGenerator (:require-macros [JR]))

(JR/register 'PaymentGatewayIdGenerator 'UniqueIdGenerator '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :IDFILE nil)
    (JR/fset this :IDFILE "paymentgatewayId")
  this)

    
(defn jinit_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
    (UniqueIdGenerator/jinit_0 this) (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :IDFILE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UniqueIdGenerator "EXT"))
        (JR/invoke-super 'UniqueIdGenerator this :jm_setFile_2 (JR/to-string-of @l_stringBuffer) (JR/fget this :IDFILE)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentGatewayIdGenerator)] (jinit_0 o) o))




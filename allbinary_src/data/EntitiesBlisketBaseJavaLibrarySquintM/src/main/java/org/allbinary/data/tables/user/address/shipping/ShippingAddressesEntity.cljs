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
;; package org.allbinary.data.tables.user.address.shipping

(ns ShippingAddressesEntity (:require-macros [JR]))

(JR/register 'ShippingAddressesEntity 'StreetAddressesEntity '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :TABLENAME nil)
    (JR/fset this :TABLENAME "shipping")
  this)

    
(defn jinit_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (StreetAddressesEntity/jinit_1 this @l_userName) (jinitfields this)
        (JR/invoke this :jm_setTableName_1 (JR/fget this :TABLENAME)))
  this)

(defn jnew_1 [p_userName ]
  (let [o (JR/alloc 'ShippingAddressesEntity)] (jinit_1 o p_userName) o))




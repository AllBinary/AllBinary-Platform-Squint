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
;; package org.allbinary.business.user.commerce.inventory.item

(ns Item (:require-macros [JR]))

(JR/register 'Item 'BasicItem '[OrderItemInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :group nil)
  (JR/fdefault this :tax nil)
  (JR/fdefault this :shippingType nil)
  (JR/fdefault this :shippingCost nil)
  (JR/fdefault this :shippedDate nil)
  (JR/fdefault this :shippingAddress nil)
  (JR/fdefault this :special nil)
  this)

    
(defn jinit_1 [this p_itemHashMap]
  (let [ l_itemHashMap (volatile! p_itemHashMap)]
        (BasicItem/jinit_1 this @l_itemHashMap) (jinitfields this)
        (JR/invoke this :jm_setData_1 @l_itemHashMap))
  this)

(defn jnew_1 [p_itemHashMap ]
  (let [o (JR/alloc 'Item)] (jinit_1 o p_itemHashMap) o))

    
(defn jinit_0 [this]
  (let [ l_EMPTY (volatile! nil)]
    (BasicItem/jinit_0 this) (jinitfields this)
        (vreset! l_EMPTY (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/fset this :group @l_EMPTY)
        (JR/fset this :tax @l_EMPTY)
        (JR/fset this :shippingType @l_EMPTY)
        (JR/fset this :shippingCost @l_EMPTY)
        (JR/fset this :shippingAddress (StreetAddress/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Item)] (jinit_0 o) o))

    
(defn jm_setData_1 [this p_itemHashMap]
  (let [ l_itemHashMap (volatile! p_itemHashMap)]
        (JR/fset this :group (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingMethodData "GROUP")))
        (JR/fset this :tax (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'OrderHistoryData "TAX")))
        (JR/fset this :shippingType (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingMethodData "NAME")))
        (JR/fset this :shippingCost (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingMethodData "COST")))
        (JR/fset this :shippedDate (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'OrderHistoryData "SHIPPEDDATE")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "NAME") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "NAME")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "STREET") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "STREET")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "CITY") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "CITY")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "STATE") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "STATE")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "CODE") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "CODE")))
        (JR/invoke @l_itemHashMap :jm_put_2 (JR/sget 'StreetAddressData "COUNTRY") (JR/invoke @l_itemHashMap :jm_get_1 (JR/sget 'ShippingAddressData "COUNTRY")))
        (JR/fset this :shippingAddress (StreetAddress/jnew_1 @l_itemHashMap))))
(JR/signature 'Item :jm_setData_1 "Ljava/util/HashMap;" 'jm_setData_1)

    
(defn jm_setGroup_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :group @l_value)))
(JR/signature 'Item :jm_setGroup_1 "Ljava/lang/String;" 'jm_setGroup_1)

    
(defn jm_setTax_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :tax @l_value)))
(JR/signature 'Item :jm_setTax_1 "Ljava/lang/String;" 'jm_setTax_1)

    
(defn jm_setShippingType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :shippingType @l_value)))
(JR/signature 'Item :jm_setShippingType_1 "Ljava/lang/String;" 'jm_setShippingType_1)

    
(defn jm_setShippingCost_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :shippingCost @l_value)))
(JR/signature 'Item :jm_setShippingCost_1 "Ljava/lang/String;" 'jm_setShippingCost_1)

    
(defn jm_setShippingAddress_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :shippingAddress @l_value)))
(JR/signature 'Item :jm_setShippingAddress_1 "Lorg/allbinary/business/user/address/StreetAddress;" 'jm_setShippingAddress_1)

    
(defn jm_setSpecial_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special @l_value)))
(JR/signature 'Item :jm_setSpecial_1 "Ljava/lang/String;" 'jm_setSpecial_1)

    
(defn jm_getGroup_0 [this]
  (let []
        (JR/fget this :group)))

    
(defn jm_getTax_0 [this]
  (let []
        (JR/fget this :tax)))

    
(defn jm_getShippingType_0 [this]
  (let []
        (JR/fget this :shippingType)))

    
(defn jm_getShippingCost_0 [this]
  (let []
        (JR/fget this :shippingCost)))

    
(defn jm_getShippingAddress_0 [this]
  (let []
        (JR/fget this :shippingAddress)))

    
(defn jm_getSpecial_0 [this]
  (let []
        (JR/fget this :special)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke-super 'BasicItem this :jm_toHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ShippingMethodData "GROUP") (JR/fget this :group))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "TAX") (JR/fget this :tax))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ShippingMethodData "NAME") (JR/fget this :shippingType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ShippingMethodData "COST") (JR/fget this :shippingCost))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderHistoryData "SHIPPEDDATE") (JR/fget this :shippedDate))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :SPECIAL) (JR/fget this :special))
        @l_hashMap))




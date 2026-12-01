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
;; package views.generic.inventory

(ns InventoryColumnUtil (:require-macros [JR]))

(JR/register 'InventoryColumnUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InventoryColumnUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventoryColumnUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InventoryColumnUtil/jstatic_instance)))

    
(defn jm_getColumnWhereLike_3 [this p_inventoryEntity p_category p_column]
  (let [ l_inventoryEntity (volatile! p_inventoryEntity) l_category (volatile! p_category) l_column (volatile! p_column) l_keywords (volatile! nil) l_vectorOfHashMaps (volatile! nil) l_size (volatile! nil) l_hashMap (volatile! nil) l_categoryName (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Start Category: ") (JR/s @l_category)) this "getKeywords")
        (vreset! l_keywords (BasicArrayListD/jnew_0))
        (vreset! l_vectorOfHashMaps (JR/invoke @l_inventoryEntity :jm_getAllRows_0))
        (vreset! l_size (JR/invoke @l_vectorOfHashMaps :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_hashMap (JR/invoke @l_vectorOfHashMaps :jm_get_1 @l_index))
            (vreset! l_categoryName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :CATEGORY)))
            (if (and (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_categoryName)) (JR/invoke @l_categoryName :jm_startsWith_1 @l_category))
                (do
                (JR/invoke @l_keywords :jm_add_1 (JR/invoke @l_hashMap :jm_get_1 @l_column))))))
        @l_keywords))
(JR/signature 'InventoryColumnUtil :jm_getColumnWhereLike_3 "Lorg/allbinary/data/tables/user/commerce/inventory/item/InventoryEntity;Ljava/lang/String;Ljava/lang/String;" 'jm_getColumnWhereLike_3)




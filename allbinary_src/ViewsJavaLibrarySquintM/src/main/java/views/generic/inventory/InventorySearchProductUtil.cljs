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

(ns InventorySearchProductUtil (:require-macros [JR]))

(JR/register 'InventorySearchProductUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InventorySearchProductUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :ITEM_NOT_FOUND nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :ITEM_NOT_FOUND "Item Not Found.")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventorySearchProductUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InventorySearchProductUtil/jstatic_instance)))

    
(defn jm_getProduct_3 [this p_abeClientInformation p_searchRequest p_product]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_searchRequest (volatile! p_searchRequest) l_product (volatile! p_product) l_inventoryEntityInterface (volatile! nil) l_itemInterface (volatile! nil) l_viewDocumentInterface (volatile! nil) l_success (volatile! nil) l_outputStr (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_inventoryEntityInterface (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (vreset! l_itemInterface (JR/invoke @l_inventoryEntityInterface :jm_getItem_1 @l_product))
            (if (some? @l_itemInterface)
                (do
                (vreset! l_viewDocumentInterface (JR/scall 'TransformStoreDocumentFactory :jm_getInstance_1 @l_searchRequest))
                (JR/invoke (JR/invoke @l_viewDocumentInterface :jm_getBaseNode_0) :jm_appendChild_1 (JR/invoke (BasicItemView/jnew_2 @l_itemInterface (BasicArrayListD/jnew_0)) :jm_toXmlNode_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))
                (vreset! l_success (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke @l_viewDocumentInterface :jm_getDoc_0)))
                (vreset! l_outputStr (JR/invoke (StoreTransformer/jnew_2 @l_abeClientInformation (TransformInfoHttpSearch/jnew_1 @l_searchRequest)) :jm_translate_1 @l_success))
                (JR/jreturn @l_outputStr))
                (do
                (JR/jreturn (JR/fget this :ITEM_NOT_FOUND)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getProduct" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Failed to getProduct"))) :else (throw jt))))))))
(JR/signature 'InventorySearchProductUtil :jm_getProduct_3 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/logic/control/search/SearchRequest;Ljava/lang/String;" 'jm_getProduct_3)




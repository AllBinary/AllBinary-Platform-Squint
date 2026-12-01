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

(ns InventoryView (:require-macros [JR]))

(JR/register 'InventoryView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'InventoryView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_inventoryEntityInterface (volatile! nil) l_inventoryNode (volatile! nil) l_itemVector (volatile! nil) l_size (volatile! nil) l_itemInterface (volatile! nil) l_node (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this "toXmlNode")))
            (vreset! l_inventoryEntityInterface (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (vreset! l_inventoryNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'InventoryData "INVENTORY")))
            (vreset! l_itemVector (JR/invoke @l_inventoryEntityInterface :jm_getItems_1 (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getStoreName_0))))
            (JR/invoke @l_inventoryNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS_ON_THIS_PAGE") (JR/to-string-of (long (JR/invoke @l_itemVector :jm_size_0)))))
            (vreset! l_size (JR/invoke @l_itemVector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_itemInterface (JR/invoke @l_itemVector :jm_get_1 @l_index))
                (if (some? @l_itemInterface)
                    (do
                    (vreset! l_node (JR/invoke (BasicItemView/jnew_2 @l_itemInterface (BasicArrayListD/jnew_0)) :jm_toXmlNode_1 @l_document))
                    (JR/invoke @l_inventoryNode :jm_appendChild_1 @l_node))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Inventory" this "toXmlNode")))))
            (JR/jreturn @l_inventoryNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'InventoryView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view Inventory")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))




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
;; package views.generic.basket

(ns BasketView (:require-macros [JR]))

(JR/register 'BasketView 'HttpStoreComponentView '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :request nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'BasketView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_inventoryEntity (volatile! nil) l_basketInterface (volatile! nil) l_basketNode (volatile! nil) l_itemsAndNumberInBasket (volatile! nil) l_numberOfResults (volatile! nil) l_items (volatile! nil) l_productArray (volatile! nil) l_size (volatile! nil) l_product (volatile! nil) l_itemInterface (volatile! nil) l_basicItemView (volatile! nil) l_node (volatile! nil) l_numberInBasket (volatile! nil) l_itemPrice (volatile! nil) l_itemTotal (volatile! nil) l_index (volatile! nil) l_totalNumberNode (volatile! nil) l_totalNumberTextNode (volatile! nil) l_totalWeightNode (volatile! nil) l_totalWeightTextNode (volatile! nil) l_subTotalNode (volatile! nil) l_subTotalTextNode (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_inventoryEntity (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (vreset! l_basketInterface (JR/invoke (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getOrder_0) :jm_getBasket_0))
            (vreset! l_basketNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'BasketData "BASKET")))
            (vreset! l_itemsAndNumberInBasket (JR/invoke @l_basketInterface :jm_getItems_0))
            (vreset! l_numberOfResults 1)
            (vreset! l_items (JR/invoke @l_itemsAndNumberInBasket :jm_keySet_0))
            (vreset! l_productArray (JR/invoke @l_items :jm_toArray_0))
            (vreset! l_size (JR/alen @l_productArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_product (JR/new-string (JR/aget* @l_productArray @l_index)))
                (vreset! l_itemInterface (JR/invoke @l_inventoryEntity :jm_getItem_1 @l_product))
                (if (some? @l_itemInterface)
                    (do
                    (vreset! l_basicItemView (BasicItemView/jnew_2 @l_itemInterface (BasicArrayListD/jnew_0)))
                    (vreset! l_node (JR/invoke @l_basicItemView :jm_toXmlNode_1 @l_document))
                    (vreset! l_numberInBasket (JR/to-string-of (JR/invoke @l_basketInterface :jm_getNumberOf_1 @l_product)))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'BasketData "ITEMTOTALINBASKET") @l_numberInBasket))
                    (vreset! l_itemPrice (JR/invoke @l_itemInterface :jm_getPrice_0))
                    (vreset! l_itemTotal (Money/jnew_1 @l_itemPrice))
                    (JR/invoke @l_itemTotal :jm_multiply_1 (JR/invoke (JR/invoke @l_basketInterface :jm_getNumberOf_1 @l_product) :jm_intValue_0))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'BasketData "ITEMTOTAL") (JR/to-string-of @l_itemTotal)))
                    (JR/invoke @l_basketNode :jm_appendChild_1 @l_node))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Product Failed: ") (JR/s @l_product)) this "toXmlNode")))
                (JR/vinc l_numberOfResults 1 :int false)))
            (vreset! l_totalNumberNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'SearchData "TOTAL_NUMBER_ITEMS")))
            (vreset! l_totalNumberTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (JR/invoke @l_basketInterface :jm_getNumberOfItems_0))))
            (JR/invoke @l_totalNumberNode :jm_appendChild_1 @l_totalNumberTextNode)
            (vreset! l_totalWeightNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'BasketData "TOTALWEIGHT")))
            (vreset! l_totalWeightTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (JR/invoke @l_basketInterface :jm_getTotalWeight_0))))
            (JR/invoke @l_totalWeightNode :jm_appendChild_1 @l_totalWeightTextNode)
            (vreset! l_subTotalNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'BasketData "SUBTOTAL")))
            (vreset! l_subTotalTextNode (JR/invoke @l_document :jm_createTextNode_1 (JR/to-string-of (JR/invoke @l_basketInterface :jm_getSubTotal_0))))
            (JR/invoke @l_subTotalNode :jm_appendChild_1 @l_subTotalTextNode)
            (JR/invoke @l_basketNode :jm_appendChild_1 @l_totalNumberNode)
            (JR/invoke @l_basketNode :jm_appendChild_1 @l_totalWeightNode)
            (JR/invoke @l_basketNode :jm_appendChild_1 @l_subTotalNode)
            (JR/jreturn @l_basketNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'BasketView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))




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
;; package admin.taghelpers

(ns BasketRequestHelper (:require-macros [JR]))

(JR/register 'BasketRequestHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :propertiesHashMap nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :num nil)
  (JR/fdefault this :MAX 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
    (JR/fset this :MAX 200)
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :propertiesHashMap @l_propertiesHashMap)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_storeName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName)))
            (do
            (JR/fset this :storeFrontInterface (StoreFront/jnew_0))))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_propertiesHashMap @l_pageContext))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'BasketRequestHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/fget this :basicItemData) :ID)))
        (JR/fset this :num (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasketData "ITEMTOTALINBASKET")))))

    
(defn jm_addItemToBasket_0 [this]
  (let [ l_basket (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (and (some? (JR/fget this :id)) (some? (JR/fget this :num)))
                (do
                (vreset! l_basket (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0) :jm_getBasket_0))
                (if (nil? (JR/invoke (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0) :jm_getItem_1 (JR/fget this :id)))
                    (do
                    (JR/jreturn false)))
                (JR/invoke @l_basket :jm_addItem_2 (JR/fget this :id) (JR/fget this :num))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Successfully added item to Basket" this "addItemToBasket()")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addItemToBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_removeItemFromBasket_0 [this]
  (let [ l_basket (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/fget this :id))
                (do
                (vreset! l_basket (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0) :jm_getBasket_0))
                (JR/invoke @l_basket :jm_removeItem_1 (JR/fget this :id))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Successfully removed item from Basket" this "removeItemFromBasket()")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "removeItemFromBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_adjustBasket_0 [this]
  (let [ l_basket (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_basket (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0) :jm_getBasket_0))
            (if (and (some? (JR/fget this :id)) (some? (JR/fget this :num)))
                (do
                (JR/invoke @l_basket :jm_adjustItem_2 (JR/fget this :id) (JR/fget this :num))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Successfull Adjusted Basket" this "adjustBasket()")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "adjustBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))




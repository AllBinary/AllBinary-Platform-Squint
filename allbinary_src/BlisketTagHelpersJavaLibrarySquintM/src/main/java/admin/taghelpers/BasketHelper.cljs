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

(ns BasketHelper (:require-macros [JR]))

(JR/register 'BasketHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :propertiesHashMap nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :MAX 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :MAX 200)
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :propertiesHashMap @l_hashMap)
        (JR/fset this :pageContext @l_pageContext)
        (vreset! l_storeName (JR/invoke (JR/fget this :propertiesHashMap) :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'BasketHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_isBasketEmpty_0 [this]
  (let [ l_basket (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_basket (JR/invoke (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0) :jm_getBasket_0))
            (if (<= (JR/invoke (JR/invoke @l_basket :jm_getNumberOfItems_0) :jm_intValue_0) 0)
                (do
                (JR/jreturn true))
                (do
                (JR/jreturn false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isBasketEmpty()" @l_e)))
            (JR/jreturn true)) :else (throw jt))))))))




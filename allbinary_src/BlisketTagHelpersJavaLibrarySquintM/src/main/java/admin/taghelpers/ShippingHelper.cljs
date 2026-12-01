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

(ns ShippingHelper (:require-macros [JR]))

(JR/register 'ShippingHelper 'TagHelper '[])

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
  (JR/fdefault this :request nil)
  (JR/fdefault this :shippingType nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'ShippingHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :shippingType (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingMethodData "NAME")))))

    
(defn jm_setShippingType_0 [this]
  (let [ l_success (volatile! nil) l_order (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successfully Set Shipping Type")
            (vreset! l_order (JR/invoke (JR/fget this :weblisketSession) :jm_getOrder_0))
            (JR/invoke @l_order :jm_setShippingMethod_1 (JR/fget this :shippingType))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "setShippingType()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view Shipping Type")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setShippingType()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))




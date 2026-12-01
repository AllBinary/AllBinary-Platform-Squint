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

(ns OrderHistoryRequestHelper (:require-macros [JR]))

(JR/register 'OrderHistoryRequestHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :groupId nil)
  (JR/fdefault this :status nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'OrderHistoryRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderData "ID")))
        (JR/fset this :groupId (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'ShippingMethodData "GROUP")))
        (JR/fset this :status (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "STATUS")))))

    
(defn jm_setOrderStatus_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (not (== (JR/invoke (JR/fget this :groupId) :jm_compareTo_1 (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :ZERO)) 0))
                (do
                (if (JR/invoke (JR/scall 'OrderItemsEntityFactory :jm_getInstance_0) :jm_isEverythingShipped_1 (JR/fget this :id))
                    (do
                    (JR/fset this :status (JR/sget 'OrderHistoryData "SHIPPED")))
                    (do
                    (JR/fset this :status (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED"))))))
            (vreset! l_success (str (JR/s "Status successfully set to: ") (JR/s (JR/fget this :status))))
            (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_setStatus_2 (JR/fget this :id) (JR/fget this :status))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Success" this "setOrderStatus()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set order status")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setOrderStatus()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_setOrderStatus_1 [this p_newStatus]
  (let [ l_newStatus (volatile! p_newStatus) l_success (volatile! nil) l_orderHistory (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (nil? @l_newStatus)
                (do
                (vreset! l_newStatus (JR/fget this :status))))
            (vreset! l_success (str (JR/s "Status successfully set to: ") (JR/s @l_newStatus)))
            (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_setStatus_2 (JR/fget this :id) @l_newStatus)
            (vreset! l_orderHistory (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrder_1 (JR/fget this :id)))
            (JR/invoke (OrderStatusEmail/jnew_2 (JR/fget this :abeClientInformation) @l_orderHistory) :jm_process_0)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Success" this "setOrderStatus()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view order table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setOrderStatus(newStatus)" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))
(JR/signature 'OrderHistoryRequestHelper :jm_setOrderStatus_1 "Ljava/lang/String;" 'jm_setOrderStatus_1)




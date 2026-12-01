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
;; package views.admin.payment.gateway

(ns PaymentGatewayComponent (:require-macros [JR]))

(JR/register 'PaymentGatewayComponent 'HttpStoreComponentView '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :paymentGatewayInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_transformInfoInterface p_paymentGatewayInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_paymentGatewayInterface (volatile! p_paymentGatewayInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :paymentGatewayInterface @l_paymentGatewayInterface))
  this)

(defn jnew_2 [p_transformInfoInterface p_paymentGatewayInterface ]
  (let [o (JR/alloc 'PaymentGatewayComponent)] (jinit_2 o p_transformInfoInterface p_paymentGatewayInterface) o))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let [ l_paymentType (volatile! nil) l_paymentGatewayDomNodeFactoryInterface (volatile! nil) l_domNodeInterface (volatile! nil)]
        (vreset! l_paymentType (JR/invoke (JR/scall 'BasicPaymentTypeUtil :jm_getInstance_0) :jm_get_1 (JR/invoke (JR/fget this :paymentGatewayInterface) :jm_getName_0)))
        (vreset! l_paymentGatewayDomNodeFactoryInterface (JR/invoke @l_paymentType :jm_getPaymentGatewayDomNodeFactoryInterface_0))
        (vreset! l_domNodeInterface (JR/invoke @l_paymentGatewayDomNodeFactoryInterface :jm_getInstance_1 (JR/fget this :paymentGatewayInterface)))
        (JR/invoke this :jm_addDomNodeInterface_1 @l_domNodeInterface)))

    
(defn jm_view_0 [this]
  (let [ l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view payment gateway")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))




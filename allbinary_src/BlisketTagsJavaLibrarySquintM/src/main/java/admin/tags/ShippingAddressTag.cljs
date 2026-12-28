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
;; package admin.tags

(ns ShippingAddressTag (:require-macros [JR]))

(JR/register 'ShippingAddressTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :value nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (ShippingAddressHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (ShippingAddressHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ShippingAddressTag)] (jinit_0 o) o))

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value p_value]
        (JR/fset this :value l_value)))
(JR/signature 'ShippingAddressTag :jm_setValue_1 "Ljava/lang/String;" 'jm_setValue_1)

    
(defn jm_set_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (ShippingAddressHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "set" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to set Shipping Address")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "set()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_setToBillingAddress_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (ShippingAddressHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "setToBillingAddress" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed Setting Shipping address to Billing Address")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setShippingAddressToBillingAddress()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "SELECT")) 0)
                        (do
                        (ShippingAddressTag/jm_set_0 this)
                        (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "SETTOBILLINGADDRESS")) 0)
                        (do
                        (ShippingAddressTag/jm_setToBillingAddress_0 this))
                        (do
                        (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0)))))))))
            (JR/jreturn (JR/sget 'ShippingAddressTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ShippingAddressTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ShippingAddressTag "SKIP_BODY"))) :else (throw jt))))))))




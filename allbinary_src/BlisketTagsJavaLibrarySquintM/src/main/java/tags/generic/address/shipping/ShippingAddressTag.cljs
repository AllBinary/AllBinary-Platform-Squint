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
;; package tags.generic.address.shipping

(ns ShippingAddressTag (:require-macros [JR]))

(JR/register 'ShippingAddressTag 'StoreValidationTransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :value nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (StoreValidationTransformTag/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ShippingAddressTag)] (jinit_0 o) o))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/invoke this :jm_getCommand_0))
                (do
                (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "VIEW")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.ViewShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "EDIT")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.EditShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "NEW")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.NewShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :INSERT)) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.AddShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DELETE)) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.DeleteShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "SELECT")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.SelectShippingAddressesView"))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'ShippingAddressData "SETTOBILLINGADDRESS")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Shipping Address View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.address.shipping.SetShippingAddressesView"))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such View Command: ") (JR/s (JR/invoke this :jm_getCommand_0)))))))))))))
                (JR/jreturn (JR/invoke-super 'StoreValidationTransformTag this :jm_doStartTag_0))))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Command Null")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ShippingAddressTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ShippingAddressTag "SKIP_BODY"))) :else (throw jt))))))))




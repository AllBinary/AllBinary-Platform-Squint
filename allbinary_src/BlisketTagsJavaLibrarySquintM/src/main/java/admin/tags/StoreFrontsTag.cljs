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

(ns StoreFrontsTag (:require-macros [JR]))

(JR/register 'StoreFrontsTag 'TableTag '[])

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

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (StoreFrontsHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (StoreFrontsRequestHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreFrontsTag)] (jinit_0 o) o))

    
(defn jm_generateSelect_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "generateSelect" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to generate storefronts select")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateSelect()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_install_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagRequestHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "install" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to generate storefronts select")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generateSelect()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_sendStoreCreatedEmails_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagRequestHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "sendStoreCreatedEmails" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to send email")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "sendStoreCreatedEmails()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_storeFrontData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (vreset! l_storeFrontData (JR/scall 'StoreFrontData :jm_getInstance_0))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget @l_storeFrontData :SELECT)) 0)
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (StoreFrontsTag/jm_generateSelect_0 this)))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget @l_storeFrontData :INSTALL)) 0)
                        (do
                        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 "current" (JR/invoke this :jm_getCurrent_0))
                        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 "total" (JR/invoke this :jm_getTotal_0))
                        (if (== (JR/invoke (JR/invoke this :jm_getCurrent_0) :jm_intValue_0) (JR/invoke (JR/invoke this :jm_getTotal_0) :jm_intValue_0))
                            (do
                            (JR/jreturn javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE)))
                        (StoreFrontsTag/jm_install_0 this))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget @l_storeFrontData :INSTALL_COMPLETE)) 0)
                        (do
                        (StoreFrontsTag/jm_sendStoreCreatedEmails_0 this))
                        (do
                        (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))))))))
            (JR/jreturn (JR/sget 'StoreFrontsTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'StoreFrontsTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'StoreFrontsTag "SKIP_BODY"))) :else (throw jt))))))))




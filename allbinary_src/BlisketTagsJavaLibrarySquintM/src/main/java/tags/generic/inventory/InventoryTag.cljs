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
;; package tags.generic.inventory

(ns InventoryTag (:require-macros [JR]))

(JR/register 'InventoryTag 'StoreValidationTransformTag '[])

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
        (StoreValidationTransformTag/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InventoryTag)] (jinit_0 o) o))

    
(defn jm_search_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil) l_e2 (volatile! nil)]
        (try (do
            (vreset! l_anyType (JR/invoke (InventoryHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "search" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to search Inventory by keyword")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "search()" @l_e)))
            (try (do
                (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_error) (JR/s "<br>")))
                (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s (str (JR/s "Exception: ") (JR/s @l_e))) (JR/s "<br>"))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception in Exception Handling" this "search()" @l_e)))) :else (throw jt)))))) :else (throw jt)))))))

    
(defn jm_viewSummary_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil) l_e2 (volatile! nil)]
        (try (do
            (vreset! l_anyType (JR/invoke (InventoryHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "viewSummary" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to View Summary")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewSummary()" @l_e)))
            (try (do
                (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_error) (JR/s "<br>")))
                (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s (str (JR/s "Exception: ") (JR/s @l_e))) (JR/s "<br>"))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception in Exception Handling" this "viewSummary())" @l_e)))) :else (throw jt)))))) :else (throw jt)))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/invoke this :jm_getCommand_0))
                (do
                (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "SEARCH")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Search Inventory View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.inventory.AutoSearchValidationInventoryView")
                    (InventoryTag/jm_search_0 this)
                    (JR/jreturn (JR/sget 'InventoryTag "EVAL_BODY_INCLUDE")))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "VIEWSUMMARY")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Inventory View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.inventory.AutoValidationInventoryView")
                    (InventoryTag/jm_viewSummary_0 this)
                    (JR/jreturn (JR/sget 'InventoryTag "EVAL_BODY_INCLUDE")))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "VIEW")) 0)
                    (do
                    (JR/invoke this :jm_setName_1 "Basic Inventory View")
                    (JR/invoke this :jm_setObjectFile_1 "views.generic.inventory.AutoValidationInventoryView")
                    (JR/jreturn (JR/invoke-super 'StoreValidationTransformTag this :jm_doStartTag_0)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such View Command: ") (JR/s (JR/invoke this :jm_getCommand_0)))))))))))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Command Null")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'InventoryTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'InventoryTag "SKIP_BODY"))) :else (throw jt))))))))




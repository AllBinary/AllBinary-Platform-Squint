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

(ns BasketTag (:require-macros [JR]))

(JR/register 'BasketTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :propertiesHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (CustomTagSupport/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasketTag)] (jinit_0 o) o))

    
(defn jm_setCommand_1 [this p_command]
  (let [ l_command (volatile! p_command)]
        (JR/fset this :command @l_command)))
(JR/signature 'BasketTag :jm_setCommand_1 "Ljava/lang/String;" 'jm_setCommand_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)))
(JR/signature 'BasketTag :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_isBasketEmpty_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_emptyBoolean (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (BasketHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "isBasketEmpty" nil))
            (vreset! l_emptyBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_emptyBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "isBasketEmpty()" @l_e)))
            (JR/jreturn true)) :else (throw jt))))))))

    
(defn jm_addItemToBasket_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_emptyBoolean (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (BasketRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "addItemToBasket" nil))
            (vreset! l_emptyBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_emptyBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add item from Basket")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addItemToBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_removeItemFromBasket_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_emptyBoolean (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (BasketRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "removeItemFromBasket" nil))
            (vreset! l_emptyBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_emptyBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to remove item from Basket")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "removeItemFromBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_adjustBasket_0 [this]
  (let [ l_anyType (volatile! nil) l_method (volatile! nil) l_emptyBoolean (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (BasketRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/fget this :propertiesHashMap) (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "adjustBasket" nil))
            (vreset! l_emptyBoolean (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn (JR/invoke @l_emptyBoolean :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to Adjust Basket")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "adjustBasket()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (some? (JR/fget this :command))
                (do
                (JR/fset this :propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
                (JR/invoke (JR/fget this :propertiesHashMap) :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
                (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'BasketData "INSERT")) 0)
                    (do
                    (if (not (JR/invoke this :jm_addItemToBasket_0))
                        (do
                        (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_println_1 "Item is not currently being sold.<p/>"))))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'BasketData "DELETE")) 0)
                    (do
                    (JR/invoke this :jm_removeItemFromBasket_0))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'BasketData "ADJUST")) 0)
                    (do
                    (JR/invoke this :jm_adjustBasket_0))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/sget 'BasketData "ISEMPTY")) 0)
                    (do
                    (if (JR/invoke this :jm_isBasketEmpty_0)
                        (do
                        (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                        (do
                        (JR/jreturn (JR/sget 'BasketTag "SKIP_BODY")))))))))))
            (JR/jreturn (JR/sget 'BasketTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'BasketTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'BasketTag "SKIP_BODY"))) :else (throw jt))))))))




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

(ns PaymentGatewayHelper (:require-macros [JR]))

(JR/register 'PaymentGatewayHelper 'BasicTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :httpServletRequest nil)
  (JR/fdefault this :portion nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_e (volatile! nil)]
    (BasicTable/jinit_0 this) (jinitfields this)
        (try (do
            (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
            (JR/fset this :httpServletRequest (JR/invoke @l_pageContext :jm_getRequest_0))
            (JR/fset this :portion (Portion/jnew_1 @l_hashMap)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'PaymentGatewayHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_insert_0 [this]
  (let [ l_paymentGatewayInterface (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayInterface (JR/invoke (PaymentGatewayInterfaceFactory/jnew_0) :jm_getInstance_1 (JR/fget this :httpServletRequest)))
            (JR/invoke @l_paymentGatewayInterface :jm_setStoreName_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0))
            (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_add_1 @l_paymentGatewayInterface)
            (vreset! l_success "Successfully Added New Payment Gateway")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "insert()")))
            (JR/jreturn (str (JR/s @l_success) (JR/s "<br/>"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "add()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br>")))) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_paymentGatewayInterface (volatile! nil) l_stringBuffer (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayInterface (JR/invoke (PaymentGatewayInterfaceFactory/jnew_0) :jm_getInstance_1 (JR/fget this :httpServletRequest)))
            (JR/invoke @l_paymentGatewayInterface :jm_setStoreName_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Gateway Name: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_paymentGatewayInterface :jm_getName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " HashMap=")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke @l_paymentGatewayInterface :jm_toHashMap_1 true)))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "update()")))
            (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_update_1 @l_paymentGatewayInterface)
            (vreset! l_success "Successfully Updated Payment Gateway information")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn (str (JR/s @l_success) (JR/s "<br/>"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to update payment gateway information")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br/>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br/>")))) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_paymentGatewayInterface (volatile! nil) l_storeName (volatile! nil) l_gatewayName (volatile! nil) l_stringBuffer (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentGatewayInterface (JR/invoke (PaymentGatewayInterfaceFactory/jnew_0) :jm_getInstance_1 (JR/fget this :httpServletRequest)))
            (JR/invoke @l_paymentGatewayInterface :jm_setStoreName_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0))
            (vreset! l_storeName (JR/invoke @l_paymentGatewayInterface :jm_getStoreName_0))
            (vreset! l_gatewayName (JR/invoke @l_paymentGatewayInterface :jm_getName_0))
            (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_remove_2 @l_storeName (JR/invoke (JR/scall 'BasicPaymentTypeUtil :jm_getInstance_0) :jm_get_1 @l_gatewayName))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Successfully Removed payment gateway where store name=")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_storeName)
            (JR/invoke @l_stringBuffer :jm_append_1 " and gateway name=")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_gatewayName)
            (vreset! l_success (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn (str (JR/s @l_success) (JR/s "<br/>"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to remove payment gateway from table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "remove()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br/>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br>")))) :else (throw jt))))))))

    
(defn jm_drop_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_dropTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this (JR/fget (JR/fget this :commonStrings) :DROP))))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to drop payment transaction result table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :DROP) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_create_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "create()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to create payment transaction result table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_restore_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_restoreTable_2 (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0) (JR/fget this :portion)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "restore()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to restore backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "restore()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_backup_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_backupTable_1 (JR/scall 'PaymentGatewayEntityFactory :jm_getInstance_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "backup()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to make backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))




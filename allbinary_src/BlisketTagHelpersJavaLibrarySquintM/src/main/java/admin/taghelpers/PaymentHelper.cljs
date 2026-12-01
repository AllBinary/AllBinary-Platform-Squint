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

(ns PaymentHelper (:require-macros [JR]))

(JR/register 'PaymentHelper 'Table '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :value nil)
  (JR/fdefault this :portion nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (Table/jinit_0 this) (jinitfields this)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/fset this :portion (Portion/jnew_1 @l_hashMap))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'PaymentHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :value (JR/invoke (JR/fget this :request) :jm_getParameter_1 "VALUE"))))

    
(defn jm_insert_0 [this]
  (let [ l_success (volatile! nil) l_paymentEntity (volatile! nil) l_paymentInterface (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successfully Added Payment")
            (vreset! l_paymentEntity (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0))
            (vreset! l_paymentInterface (JR/scall 'PaymentFactory :jm_getInstance_1 (JR/fget this :request)))
            (JR/invoke @l_paymentEntity :jm_add_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) @l_paymentInterface)
            (JR/invoke @l_paymentEntity :jm_setDefault_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) (long (JR/invoke @l_paymentEntity :jm_getLastId_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "addPayment()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add Payment")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addPayment()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_select_0 [this]
  (let [ l_success (volatile! nil) l_paymentEntity (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successfully Selected Payment")
            (vreset! l_paymentEntity (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0))
            (JR/invoke @l_paymentEntity :jm_setDefault_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) (long (JR/fget this :value)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "selectPayment()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to select Payment")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "selectPayment()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_success (volatile! nil) l_paymentEntity (volatile! nil) l_paymentInterface (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successfully Removed Payment")
            (vreset! l_paymentEntity (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0))
            (JR/invoke @l_paymentEntity :jm_remove_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) (long (JR/fget this :value)))
            (vreset! l_paymentInterface (JR/invoke @l_paymentEntity :jm_getDefault_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0)))
            (if (nil? @l_paymentInterface)
                (do
                (JR/invoke @l_paymentEntity :jm_setDefault_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) (long (JR/invoke @l_paymentEntity :jm_getLastId_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "removePayment()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to remove Payment")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "removePayment()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_drop_0 [this]
  (let [ l_paymentEntity (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentEntity (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0))
            (vreset! l_success (JR/invoke @l_paymentEntity :jm_dropTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this (JR/fget (JR/fget this :commonStrings) :DROP))))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to drop Admin table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :DROP) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_create_0 [this]
  (let [ l_paymentEntity (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_paymentEntity (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0))
            (vreset! l_success (JR/invoke @l_paymentEntity :jm_createTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "create()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to create user table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_restore_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_restoreTable_2 (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0) (JR/fget this :portion)))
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
            (vreset! l_success "Backup Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_backupTable_1 (JR/invoke (JR/scall 'PaymentEntityFactory :jm_getInstance_0) :jm_getPaymentEntityInstance_0)))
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

    
(defn jm_update_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))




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
;; package org.allbinary.business.user.role

(ns UserRoleFactory (:require-macros [JR]))

(JR/register 'UserRoleFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UserRoleFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicUserRoleFactory nil)
  (JR/fdefault this :INSTALLER nil)
  (JR/fdefault this :ADMINISTRATOR nil)
  (JR/fdefault this :CUSTOMER nil)
  (JR/fdefault this :SUBSCRIBERCUSTOMER nil)
  (JR/fdefault this :WHOLESALECUSTOMER nil)
  (JR/fdefault this :STOREMANAGER nil)
  (JR/fdefault this :PRODUCTMANAGER nil)
  (JR/fdefault this :CUSTOMERMANAGER nil)
  (JR/fdefault this :PAYMENTMANAGER nil)
  (JR/fdefault this :ORDERMANAGER nil)
  (JR/fdefault this :WEBMANAGER nil)
  (JR/fdefault this :REVIEWER nil)
  (JR/fdefault this :SHIPPING nil)
  (JR/fdefault this :ADJUSTER nil)
  (JR/fdefault this :WORKFLOWEDITOR nil)
  (JR/fdefault this :WIZARD nil)
  (JR/fdefault this :VIEWEDITOR nil)
    (JR/fset this :basicUserRoleFactory (JR/scall 'BasicUserRoleFactory :jm_getInstance_0))
    (JR/fset this :INSTALLER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :INSTALLER) nil))
    (JR/fset this :ADMINISTRATOR (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :ADMINISTRATOR) (AdminUserFactory/jnew_0)))
    (JR/fset this :CUSTOMER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :CUSTOMER) (UserFactory/jnew_0)))
    (JR/fset this :SUBSCRIBERCUSTOMER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :SUBSCRIBERCUSTOMER) (SubscriberUserFactory/jnew_0)))
    (JR/fset this :WHOLESALECUSTOMER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :WHOLESALECUSTOMER) (WholesaleUserFactory/jnew_0)))
    (JR/fset this :STOREMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :STOREMANAGER) (StoreAdminUserFactory/jnew_0)))
    (JR/fset this :PRODUCTMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :PRODUCTMANAGER) (ProductStoreAdminUserFactory/jnew_0)))
    (JR/fset this :CUSTOMERMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :CUSTOMERMANAGER) (CustomerStoreAdminUserFactory/jnew_0)))
    (JR/fset this :PAYMENTMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :PAYMENTMANAGER) (PaymentStoreAdminUserFactory/jnew_0)))
    (JR/fset this :ORDERMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :ORDERMANAGER) (OrderStoreAdminUserFactory/jnew_0)))
    (JR/fset this :WEBMANAGER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :WEBMANAGER) (WebStoreAdminUserFactory/jnew_0)))
    (JR/fset this :REVIEWER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :REVIEWER) (ReviewOrderStoreAdminUserFactory/jnew_0)))
    (JR/fset this :SHIPPING (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :SHIPPING) (ShipOrderStoreAdminUserFactory/jnew_0)))
    (JR/fset this :ADJUSTER (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :ADJUSTER) (AdjustOrderStoreAdminUserFactory/jnew_0)))
    (JR/fset this :WORKFLOWEDITOR (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :WORKFLOWEDITOR) (WorkflowEditorWebStoreAdminUserFactory/jnew_0)))
    (JR/fset this :WIZARD (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :WIZARD) (WizardWebStoreAdminUserFactory/jnew_0)))
    (JR/fset this :VIEWEDITOR (UserRoleB/jnew_2 (JR/fget (JR/fget this :basicUserRoleFactory) :VIEWEDITOR) (ViewEditorWebStoreAdminUserFactory/jnew_0)))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'UserRoleFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UserRoleFactory/jstatic_instance)))




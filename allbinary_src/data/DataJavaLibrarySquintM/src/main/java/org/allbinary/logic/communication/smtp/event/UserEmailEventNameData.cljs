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
;; package org.allbinary.logic.communication.smtp.event

(ns UserEmailEventNameData (:require-macros [JR]))

(JR/register 'UserEmailEventNameData nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_userNameEvenNameHashMap (atom nil))
(def jsv_nextId (atom 0))
(def jsv_INSTALLER (atom nil))
(def jsv_EXCEPTION (atom nil))
(def jsv_LOGGEDEXCEPTION (atom nil))
(def jsv_ERROR (atom nil))
(def jsv_OUTOFMEMORY (atom nil))
(def jsv_ADMINGENERATINGSTATICPAGES (atom nil))
(def jsv_STOREERROROCCURRED (atom nil))
(def jsv_STOREOUTOFMEMORY (atom nil))
(def jsv_STORECREATED (atom nil))
(def jsv_STOREOPENED (atom nil))
(def jsv_STORECLOSED (atom nil))
(def jsv_STOREGENERATINGSTATICPAGES (atom nil))
(def jsv_PRODUCTISOUT (atom nil))
(def jsv_PRODUCTISAVAILABLE (atom nil))
(def jsv_PRODUCTISOLD (atom nil))
(def jsv_PRODUCTISONSALE (atom nil))
(def jsv_PRODUCTSALEISOVER (atom nil))
(def jsv_ORDERPREPROCESSING (atom nil))
(def jsv_ORDERPROCESSING (atom nil))
(def jsv_ORDERCANCELLED (atom nil))
(def jsv_ORDERPARTIALLYSHIPPED (atom nil))
(def jsv_ORDERSHIPPED (atom nil))
(def jsv_QUOTEREQUEST (atom nil))
(def jsv_NEWPASSWORD (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_userNameEvenNameHashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_userNameEvenNameHashMap)
(defn jstatic_set_userNameEvenNameHashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_userNameEvenNameHashMap v))
(defn jstatic_nextId [] (JR/ensure-init jclinit-state jclinit) @jsv_nextId)
(defn jstatic_set_nextId [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_nextId v))
(defn jstatic_INSTALLER [] (JR/ensure-init jclinit-state jclinit) @jsv_INSTALLER)
(defn jstatic_set_INSTALLER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_INSTALLER v))
(defn jstatic_EXCEPTION [] (JR/ensure-init jclinit-state jclinit) @jsv_EXCEPTION)
(defn jstatic_set_EXCEPTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXCEPTION v))
(defn jstatic_LOGGEDEXCEPTION [] (JR/ensure-init jclinit-state jclinit) @jsv_LOGGEDEXCEPTION)
(defn jstatic_set_LOGGEDEXCEPTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOGGEDEXCEPTION v))
(defn jstatic_ERROR [] (JR/ensure-init jclinit-state jclinit) @jsv_ERROR)
(defn jstatic_set_ERROR [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ERROR v))
(defn jstatic_OUTOFMEMORY [] (JR/ensure-init jclinit-state jclinit) @jsv_OUTOFMEMORY)
(defn jstatic_set_OUTOFMEMORY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_OUTOFMEMORY v))
(defn jstatic_ADMINGENERATINGSTATICPAGES [] (JR/ensure-init jclinit-state jclinit) @jsv_ADMINGENERATINGSTATICPAGES)
(defn jstatic_set_ADMINGENERATINGSTATICPAGES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADMINGENERATINGSTATICPAGES v))
(defn jstatic_STOREERROROCCURRED [] (JR/ensure-init jclinit-state jclinit) @jsv_STOREERROROCCURRED)
(defn jstatic_set_STOREERROROCCURRED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STOREERROROCCURRED v))
(defn jstatic_STOREOUTOFMEMORY [] (JR/ensure-init jclinit-state jclinit) @jsv_STOREOUTOFMEMORY)
(defn jstatic_set_STOREOUTOFMEMORY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STOREOUTOFMEMORY v))
(defn jstatic_STORECREATED [] (JR/ensure-init jclinit-state jclinit) @jsv_STORECREATED)
(defn jstatic_set_STORECREATED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STORECREATED v))
(defn jstatic_STOREOPENED [] (JR/ensure-init jclinit-state jclinit) @jsv_STOREOPENED)
(defn jstatic_set_STOREOPENED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STOREOPENED v))
(defn jstatic_STORECLOSED [] (JR/ensure-init jclinit-state jclinit) @jsv_STORECLOSED)
(defn jstatic_set_STORECLOSED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STORECLOSED v))
(defn jstatic_STOREGENERATINGSTATICPAGES [] (JR/ensure-init jclinit-state jclinit) @jsv_STOREGENERATINGSTATICPAGES)
(defn jstatic_set_STOREGENERATINGSTATICPAGES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_STOREGENERATINGSTATICPAGES v))
(defn jstatic_PRODUCTISOUT [] (JR/ensure-init jclinit-state jclinit) @jsv_PRODUCTISOUT)
(defn jstatic_set_PRODUCTISOUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRODUCTISOUT v))
(defn jstatic_PRODUCTISAVAILABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_PRODUCTISAVAILABLE)
(defn jstatic_set_PRODUCTISAVAILABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRODUCTISAVAILABLE v))
(defn jstatic_PRODUCTISOLD [] (JR/ensure-init jclinit-state jclinit) @jsv_PRODUCTISOLD)
(defn jstatic_set_PRODUCTISOLD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRODUCTISOLD v))
(defn jstatic_PRODUCTISONSALE [] (JR/ensure-init jclinit-state jclinit) @jsv_PRODUCTISONSALE)
(defn jstatic_set_PRODUCTISONSALE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRODUCTISONSALE v))
(defn jstatic_PRODUCTSALEISOVER [] (JR/ensure-init jclinit-state jclinit) @jsv_PRODUCTSALEISOVER)
(defn jstatic_set_PRODUCTSALEISOVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PRODUCTSALEISOVER v))
(defn jstatic_ORDERPREPROCESSING [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERPREPROCESSING)
(defn jstatic_set_ORDERPREPROCESSING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERPREPROCESSING v))
(defn jstatic_ORDERPROCESSING [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERPROCESSING)
(defn jstatic_set_ORDERPROCESSING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERPROCESSING v))
(defn jstatic_ORDERCANCELLED [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERCANCELLED)
(defn jstatic_set_ORDERCANCELLED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERCANCELLED v))
(defn jstatic_ORDERPARTIALLYSHIPPED [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERPARTIALLYSHIPPED)
(defn jstatic_set_ORDERPARTIALLYSHIPPED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERPARTIALLYSHIPPED v))
(defn jstatic_ORDERSHIPPED [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDERSHIPPED)
(defn jstatic_set_ORDERSHIPPED [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDERSHIPPED v))
(defn jstatic_QUOTEREQUEST [] (JR/ensure-init jclinit-state jclinit) @jsv_QUOTEREQUEST)
(defn jstatic_set_QUOTEREQUEST [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_QUOTEREQUEST v))
(defn jstatic_NEWPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_NEWPASSWORD)
(defn jstatic_set_NEWPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEWPASSWORD v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (JR/jvm-new java.lang.Object))
    (reset! jsv_userNameEvenNameHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
    (reset! jsv_nextId 0)
    (reset! jsv_INSTALLER (UserEmailEventNameData/jnew_1 "Installer"))
    (reset! jsv_EXCEPTION (UserEmailEventNameData/jnew_1 "Exception"))
    (reset! jsv_LOGGEDEXCEPTION (UserEmailEventNameData/jnew_1 "Logged Exception"))
    (reset! jsv_ERROR (UserEmailEventNameData/jnew_1 "Error"))
    (reset! jsv_OUTOFMEMORY (UserEmailEventNameData/jnew_1 "Out Of Memory Error"))
    (reset! jsv_ADMINGENERATINGSTATICPAGES (UserEmailEventNameData/jnew_1 "Admin Generating Static Pages"))
    (reset! jsv_STOREERROROCCURRED (UserEmailEventNameData/jnew_1 "Store Error Occurred"))
    (reset! jsv_STOREOUTOFMEMORY (UserEmailEventNameData/jnew_1 "Store Out Of Memory Error"))
    (reset! jsv_STORECREATED (UserEmailEventNameData/jnew_1 "Store Created"))
    (reset! jsv_STOREOPENED (UserEmailEventNameData/jnew_1 "Store Opened"))
    (reset! jsv_STORECLOSED (UserEmailEventNameData/jnew_1 "Store Closed"))
    (reset! jsv_STOREGENERATINGSTATICPAGES (UserEmailEventNameData/jnew_1 "Store Generating Static Pages"))
    (reset! jsv_PRODUCTISOUT (UserEmailEventNameData/jnew_1 "Product Is Out"))
    (reset! jsv_PRODUCTISAVAILABLE (UserEmailEventNameData/jnew_1 "Product Is Available"))
    (reset! jsv_PRODUCTISOLD (UserEmailEventNameData/jnew_1 "Product Is Old"))
    (reset! jsv_PRODUCTISONSALE (UserEmailEventNameData/jnew_1 "Product Is On Sale"))
    (reset! jsv_PRODUCTSALEISOVER (UserEmailEventNameData/jnew_1 "Product Sale Is Over"))
    (reset! jsv_ORDERPREPROCESSING (UserEmailEventNameData/jnew_1 (JR/sget 'OrderHistoryData "PREPROCESSING")))
    (reset! jsv_ORDERPROCESSING (UserEmailEventNameData/jnew_1 (JR/sget 'OrderHistoryData "PROCESSING")))
    (reset! jsv_ORDERCANCELLED (UserEmailEventNameData/jnew_1 (JR/sget 'OrderHistoryData "CANCELLED")))
    (reset! jsv_ORDERPARTIALLYSHIPPED (UserEmailEventNameData/jnew_1 (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED")))
    (reset! jsv_ORDERSHIPPED (UserEmailEventNameData/jnew_1 (JR/sget 'OrderHistoryData "SHIPPED")))
    (reset! jsv_QUOTEREQUEST (UserEmailEventNameData/jnew_1 "Quote Request"))
    (reset! jsv_NEWPASSWORD (UserEmailEventNameData/jnew_1 "New Password"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :eventNameId 0)
  (JR/fdefault this :eventHandlerName nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
  this)

    
(defn jinit_1 [this p_eventHandlerName]
  (let [ l_eventHandlerName p_eventHandlerName]
    nil (jinitfields this)
        (JR/fset this :eventHandlerName l_eventHandlerName)
        (UserEmailEventNameData/jm_initNextId_0 this)
        (JR/invoke (UserEmailEventNameData/jstatic_userNameEvenNameHashMap) :jm_put_2 (JR/fget this :eventHandlerName) this))
  this)

(defn jnew_1 [p_eventHandlerName ]
  (let [o (JR/alloc 'UserEmailEventNameData)] (jinit_1 o p_eventHandlerName) o))

    
(defn jm_initNextId_0 [this]
  (let []
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :eventNameId (UserEmailEventNameData/jstatic_nextId))
            (JR/ginc (fn [] (UserEmailEventNameData/jstatic_nextId)) (fn [v] (UserEmailEventNameData/jstatic_set_nextId v)) 1 :int false))))

    
(defn jm_isEvent_1 [this p_userEmailEventNameString]
  (let [ l_userEmailEventNameString p_userEmailEventNameString]
        (JR/invoke (UserEmailEventNameData/jstatic_userNameEvenNameHashMap) :jm_containsKey_1 l_userEmailEventNameString)))
(JR/signature 'UserEmailEventNameData :jm_isEvent_1 "Ljava/lang/String;" 'jm_isEvent_1)

    
(defn jm_getInstance_1 [p_userEmailEventNameString]
  (let [this nil l_userEmailEventNameString p_userEmailEventNameString l_userEmailEventNameData (volatile! nil)](JR/method
        (JR/locking (UserEmailEventNameData/jstatic_CLASS_LOCK_OBJECT)
            (vreset! l_userEmailEventNameData (JR/invoke (UserEmailEventNameData/jstatic_userNameEvenNameHashMap) :jm_get_1 l_userEmailEventNameString))
            (if (nil? @l_userEmailEventNameData)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception)))
                (do
                (JR/jreturn @l_userEmailEventNameData)))))))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :eventHandlerName)))




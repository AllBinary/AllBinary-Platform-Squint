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
;; package org.allbinary.logic.java.proxy

(ns InterfaceCastProxy (:require-macros [JR]))

(JR/register 'InterfaceCastProxy nil '[java.lang.reflect.InvocationHandler])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :anyType nil)
  this)

    
(defn jinit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
    nil (jinitfields this)
        (JR/fset this :anyType @l_anyType))
  this)

(defn jnew_1 [p_anyType ]
  (let [o (JR/alloc 'InterfaceCastProxy)] (jinit_1 o p_anyType) o))

    
(defn jm_newInstance_1 [p_anyType]
  (let [this nil l_anyType (volatile! p_anyType)]
        (java.lang.reflect.Proxy/newProxyInstance (JR/invoke (JR/class-name @l_anyType) :jm_getClassLoader_0) (JR/invoke (JR/class-name @l_anyType) :jm_getInterfaces_0) (InterfaceCastProxy/jnew_1 @l_anyType))))

    
(defn jm_invoke_3 [this p_proxyObject p_proxyMethod p_proxyArgs]
  (let [ l_proxyObject (volatile! p_proxyObject) l_proxyMethod (volatile! p_proxyMethod) l_proxyArgs (volatile! p_proxyArgs) l_methodName (volatile! nil) l_realMethod (volatile! nil)]
        (vreset! l_methodName (JR/invoke @l_proxyMethod :jm_getName_0))
        (vreset! l_realMethod (JR/invoke (JR/class-name (JR/fget this :anyType)) :jm_getMethod_2 @l_methodName (JR/invoke @l_proxyMethod :jm_getParameterTypes_0)))
        (if (not (JR/invoke @l_realMethod :jm_isAccessible_0))
            (do
            (JR/invoke @l_realMethod :jm_setAccessible_1 true)))
        (JR/invoke @l_proxyMethod :jm_invoke_2 (JR/fget this :anyType) @l_proxyArgs)))
(JR/signature 'InterfaceCastProxy :jm_invoke_3 "Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;" 'jm_invoke_3)




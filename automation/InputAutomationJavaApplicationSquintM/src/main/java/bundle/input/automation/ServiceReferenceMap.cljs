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
;; package bundle.input.automation

(ns ServiceReferenceMap (:require-macros [JR]))

(JR/register 'ServiceReferenceMap nil '[java.util.Map])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :serviceReference nil)
  this)

    
(defn jinit_1 [this p_serviceReference]
  (let [ l_serviceReference (volatile! p_serviceReference)]
    nil (jinitfields this)
        (JR/fset this :serviceReference @l_serviceReference))
  this)

(defn jnew_1 [p_serviceReference ]
  (let [o (JR/alloc 'ServiceReferenceMap)] (jinit_1 o p_serviceReference) o))

    
(defn jm_size_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_isEmpty_0 [this]
  (let []
        false))

    
(defn jm_containsKey_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        false))
(JR/signature 'ServiceReferenceMap :jm_containsKey_1 "Ljava/lang/Object;" 'jm_containsKey_1)

    
(defn jm_containsValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        false))
(JR/signature 'ServiceReferenceMap :jm_containsValue_1 "Ljava/lang/Object;" 'jm_containsValue_1)

    
(defn jm_get_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        (JR/invoke (JR/fget this :serviceReference) :jm_getProperty_1 @l_key)))
(JR/signature 'ServiceReferenceMap :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)

    
(defn jm_put_2 [this p_key p_value]
  (let [ l_key (volatile! p_key) l_value (volatile! p_value)]
        nil))
(JR/signature 'ServiceReferenceMap :jm_put_2 "Ljava/lang/Object;Ljava/lang/Object;" 'jm_put_2)

    
(defn jm_remove_1 [this p_key]
  (let [ l_key (volatile! p_key)]
        nil))
(JR/signature 'ServiceReferenceMap :jm_remove_1 "Ljava/lang/Object;" 'jm_remove_1)

    
(defn jm_putAll_1 [this p_m]
  (let [ l_m (volatile! p_m)]
        nil))
(JR/signature 'ServiceReferenceMap :jm_putAll_1 "Ljava/util/Map;" 'jm_putAll_1)

    
(defn jm_clear_0 [this]
  (let []
        nil))

    
(defn jm_keySet_0 [this]
  (let [ l_keyStringArray (volatile! nil)]
        (vreset! l_keyStringArray (JR/invoke (JR/fget this :serviceReference) :jm_getPropertyKeys_0))
        nil))

    
(defn jm_values_0 [this]
  (let []
        nil))

    
(defn jm_entrySet_0 [this]
  (let []
        nil))

    
(defn jm_toString_1 [p_map]
  (let [this nil l_map (volatile! p_map) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/to-string-of @l_stringBuffer)))




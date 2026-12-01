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
;; package org.allbinary.business.context.modules.storefront.statistics.users

(ns StoreFrontUsersStatistics (:require-macros [JR]))

(JR/register 'StoreFrontUsersStatistics nil '[StoreFrontUsersStatisticsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :totalNumberOfUsers nil)
  (JR/fdefault this :totalUsersByRoleHashMap nil)
  this)

    
(defn jinit_1 [this p_storeFrontInterface]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_userEntityInterface (volatile! nil) l_userVector (volatile! nil) l_size (volatile! nil) l_userInterface (volatile! nil) l_nextUserRole (volatile! nil) l_currentNumberOfUsersForRole (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :totalUsersByRoleHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_userEntityInterface (JR/scall 'UserEntityFactory :jm_getInstance_0))
        (vreset! l_userVector (JR/invoke @l_userEntityInterface :jm_getCustomers_0))
        (JR/fset this :totalNumberOfUsers (long (JR/invoke @l_userVector :jm_size_0)))
        (vreset! l_size (JR/invoke @l_userVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_userInterface (JR/invoke @l_userVector :jm_get_1 @l_index))
            (vreset! l_nextUserRole (JR/invoke @l_userInterface :jm_getRole_0))
            (vreset! l_currentNumberOfUsersForRole (JR/invoke this :jm_getNewTotal_1 @l_nextUserRole))
            (JR/invoke (JR/fget this :totalUsersByRoleHashMap) :jm_put_2 @l_nextUserRole @l_currentNumberOfUsersForRole))))
  this)

(defn jnew_1 [p_storeFrontInterface ]
  (let [o (JR/alloc 'StoreFrontUsersStatistics)] (jinit_1 o p_storeFrontInterface) o))

    
(defn jm_getNewTotal_1 [this p_userRole]
  (let [ l_userRole (volatile! p_userRole) l_numberOfUsersForRoleLong (volatile! nil)]
        (vreset! l_numberOfUsersForRoleLong (JR/invoke (JR/fget this :totalUsersByRoleHashMap) :jm_get_1 @l_userRole))
        (if (nil? @l_numberOfUsersForRoleLong)
            (do
            (vreset! l_numberOfUsersForRoleLong (long 0))))
        (long (JR/unchecked-add (JR/invoke @l_numberOfUsersForRoleLong :jm_longValue_0) 1))))
(JR/signature 'StoreFrontUsersStatistics :jm_getNewTotal_1 "Lorg/allbinary/business/user/role/UserRole;" 'jm_getNewTotal_1)

    
(defn jm_getNumberOfUsers_0 [this]
  (let []
        (JR/fget this :totalNumberOfUsers)))

    
(defn jm_getNumberOfUsersByRole_1 [this p_role]
  (let [ l_role (volatile! p_role) l_totalForRole (volatile! nil)]
        (vreset! l_totalForRole (JR/invoke (JR/fget this :totalUsersByRoleHashMap) :jm_get_1 @l_role))
        @l_totalForRole))
(JR/signature 'StoreFrontUsersStatistics :jm_getNumberOfUsersByRole_1 "Ljava/lang/String;" 'jm_getNumberOfUsersByRole_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_setOfUserRoles (volatile! nil) l_nextUserRole (volatile! nil) l_userRoleArray (volatile! nil) l_size (volatile! nil) l_totalForRole (volatile! nil) l_index (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontUsersStatisticsData :jm_getInstance_0) :NUMBEROFUSERS) (JR/to-string-of (JR/invoke this :jm_getNumberOfUsers_0)))
        (vreset! l_setOfUserRoles (JR/invoke (JR/fget this :totalUsersByRoleHashMap) :jm_keySet_0))
        (vreset! l_nextUserRole nil)
        (vreset! l_userRoleArray (JR/invoke @l_setOfUserRoles :jm_toArray_0))
        (vreset! l_size (JR/alen @l_userRoleArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextUserRole (JR/aget* @l_userRoleArray @l_index))
            (vreset! l_totalForRole (JR/invoke (JR/fget this :totalUsersByRoleHashMap) :jm_get_1 @l_nextUserRole))
            (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of @l_nextUserRole) (JR/to-string-of @l_totalForRole))))
        @l_hashMap))

    
(defn jm_toVector_0 [this]
  (let []
        nil))

    
(defn jm_getKey_0 [this]
  (let []
        nil))




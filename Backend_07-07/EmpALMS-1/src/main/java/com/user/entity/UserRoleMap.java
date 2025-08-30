package com.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_role_map")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRoleMap {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
 
    @ManyToOne
    private UserProfile user;
 
    @ManyToOne
    private Role role;

	public UserRoleMap(UserProfile user, Role role) {
		super();
		this.user = user;
		this.role = role;
	}
}
